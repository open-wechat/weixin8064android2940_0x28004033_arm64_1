package com.tencent.tav.asset;

import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes13.dex */
public class MutableComposition extends Composition<MutableCompositionTrack> {
    public MutableComposition() {
        setNaturalSize(new CGSize(0.0f, 0.0f));
    }

    private int getCorrectTrackID(int i16) {
        boolean z16;
        Iterator it = ((Composition) this).tracks.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            if (((MutableCompositionTrack) it.next()).getTrackID() == i16) {
                z16 = true;
                break;
            }
        }
        if (!z16 && i16 > 0) {
            return i16;
        }
        if (i16 == -1) {
            int i17 = this.trackIndex;
            this.trackIndex = i17 + 1;
            return i17;
        }
        int i18 = this.trackIndex;
        if (i18 >= i16) {
            this.trackIndex = i18 + 1;
            return i18;
        }
        this.trackIndex = i16;
        return i16;
    }

    public MutableCompositionTrack addMutableTrackWithMediaType(int i16, int i17) {
        MutableCompositionTrack mutableCompositionTrack = new MutableCompositionTrack(i16, getCorrectTrackID(i17));
        mutableCompositionTrack.setNaturalSize(getNaturalSize());
        ((Composition) this).tracks.add(mutableCompositionTrack);
        this.trackCount++;
        return mutableCompositionTrack;
    }

    @Override // com.tencent.tav.asset.Asset
    public CGSize getNaturalSize() {
        if (this.naturalSize.equals(CGSize.CGSizeZero)) {
            for (CTrack ctrack : ((Composition) this).tracks) {
                if (ctrack.enabled) {
                    return ctrack.getNaturalSize();
                }
            }
        }
        return this.naturalSize;
    }

    @Override // com.tencent.tav.asset.Asset
    public int getPreferRotation() {
        if (this.preferRotation == 0) {
            for (CTrack ctrack : ((Composition) this).tracks) {
                if (ctrack.enabled) {
                    return ctrack.getPreferredRotation();
                }
            }
        }
        return this.preferRotation;
    }

    @Override // com.tencent.tav.asset.Composition, com.tencent.tav.asset.Asset
    public List<MutableCompositionTrack> getTracks() {
        Objects.toString(((Composition) this).tracks);
        return ((Composition) this).tracks;
    }

    public void insertEmptyTimeRange(CMTimeRange cMTimeRange) {
        Iterator it = ((Composition) this).tracks.iterator();
        while (it.hasNext()) {
            ((MutableCompositionTrack) it.next()).insertEmptyTimeRange(cMTimeRange);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (r4 != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        r4 = r3.getMediaType();
        r5 = r9.trackIndex;
        r9.trackIndex = r5 + 1;
        r4 = addMutableTrackWithMediaType(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        if (r4.insertTimeRange(r10, r3, r12) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0077, code lost:
    
        r0.add(java.lang.Integer.valueOf(r4.getTrackID()));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean insertTimeRange(com.tencent.tav.coremedia.CMTimeRange r10, com.tencent.tav.asset.Asset r11, com.tencent.tav.coremedia.CMTime r12) {
        /*
            r9 = this;
            com.tencent.tav.coremedia.CMTime r0 = r10.getDuration()
            long r0 = r0.value
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            if (r0 <= 0) goto Laa
            if (r11 == 0) goto Laa
            int r0 = r11.getTrackCount()
            if (r0 != 0) goto L17
            goto Laa
        L17:
            java.util.List r11 = r11.getTracks()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2 = r1
        L21:
            int r3 = r11.size()
            r4 = 1
            if (r2 >= r3) goto L85
            java.lang.Object r3 = r11.get(r2)
            com.tencent.tav.asset.AssetTrack r3 = (com.tencent.tav.asset.AssetTrack) r3
            r5 = r2
        L2f:
            java.util.List<CTrack extends com.tencent.tav.asset.CompositionTrack> r6 = r9.tracks
            int r6 = r6.size()
            if (r5 >= r6) goto L5f
            java.util.List<CTrack extends com.tencent.tav.asset.CompositionTrack> r6 = r9.tracks
            java.lang.Object r6 = r6.get(r5)
            com.tencent.tav.asset.MutableCompositionTrack r6 = (com.tencent.tav.asset.MutableCompositionTrack) r6
            int r7 = r6.getMediaType()
            int r8 = r3.getMediaType()
            if (r7 != r8) goto L5c
            boolean r5 = r6.insertTimeRange(r10, r3, r12)
            if (r5 != 0) goto L50
            return r1
        L50:
            int r5 = r6.getTrackID()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r0.add(r5)
            goto L60
        L5c:
            int r5 = r5 + 1
            goto L2f
        L5f:
            r4 = r1
        L60:
            if (r4 != 0) goto L82
            int r4 = r3.getMediaType()
            int r5 = r9.trackIndex
            int r6 = r5 + 1
            r9.trackIndex = r6
            com.tencent.tav.asset.MutableCompositionTrack r4 = r9.addMutableTrackWithMediaType(r4, r5)
            boolean r3 = r4.insertTimeRange(r10, r3, r12)
            if (r3 != 0) goto L77
            return r1
        L77:
            int r3 = r4.getTrackID()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.add(r3)
        L82:
            int r2 = r2 + 1
            goto L21
        L85:
            java.util.List<CTrack extends com.tencent.tav.asset.CompositionTrack> r11 = r9.tracks
            java.util.Iterator r11 = r11.iterator()
        L8b:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto La9
            java.lang.Object r12 = r11.next()
            com.tencent.tav.asset.MutableCompositionTrack r12 = (com.tencent.tav.asset.MutableCompositionTrack) r12
            int r1 = r12.getTrackID()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r1 = r0.contains(r1)
            if (r1 != 0) goto L8b
            r12.insertEmptyTimeRange(r10)
            goto L8b
        La9:
            return r4
        Laa:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tav.asset.MutableComposition.insertTimeRange(com.tencent.tav.coremedia.CMTimeRange, com.tencent.tav.asset.Asset, com.tencent.tav.coremedia.CMTime):boolean");
    }

    public MutableCompositionTrack mutableTrackCompatibleWithTrack(AssetTrack assetTrack) {
        if (assetTrack == null || assetTrack.getAsset() == null) {
            return null;
        }
        MutableCompositionTrack mutableCompositionTrack = new MutableCompositionTrack(assetTrack.getMediaType(), getCorrectTrackID(-1));
        mutableCompositionTrack.insertTimeRange(assetTrack.getTimeRange(), assetTrack, CMTime.CMTimeZero);
        mutableCompositionTrack.setPreferredTransform(assetTrack.getPreferredTransform());
        mutableCompositionTrack.setPreferredRotation(assetTrack.getPreferredRotation());
        mutableCompositionTrack.setPreferredVolume(assetTrack.getPreferredVolume());
        return mutableCompositionTrack;
    }

    public void removeTimeRange(CMTimeRange cMTimeRange) {
        Iterator it = ((Composition) this).tracks.iterator();
        while (it.hasNext()) {
            ((MutableCompositionTrack) it.next()).removeTimeRange(cMTimeRange);
        }
    }

    public void removeTrack(CompositionTrack compositionTrack) {
        int i16 = 0;
        while (i16 < ((Composition) this).tracks.size()) {
            if (((MutableCompositionTrack) ((Composition) this).tracks.get(i16)) == compositionTrack) {
                ((Composition) this).tracks.remove(i16);
                i16--;
            }
            i16++;
        }
    }

    public void scaleTimeRange(CMTimeRange cMTimeRange, CMTime cMTime) {
        Iterator it = ((Composition) this).tracks.iterator();
        while (it.hasNext()) {
            ((MutableCompositionTrack) it.next()).scaleTimeRange(cMTimeRange, cMTime);
        }
    }

    public void setNaturalSize(CGSize cGSize) {
        this.naturalSize = cGSize;
        for (CTrack ctrack : ((Composition) this).tracks) {
            if (ctrack != null && ctrack.getMediaType() == 1 && ctrack.getNaturalSize() == null) {
                ctrack.setNaturalSize(cGSize);
            }
        }
    }

    public void setPreferRotation(int i16) {
        this.preferRotation = i16;
    }

    public void setPreferredVolume(float f16) {
        this.preferredVolume = f16;
    }

    @Override // com.tencent.tav.asset.Asset
    public List<MutableCompositionTrack> tracksWithMediaType(int i16) {
        ArrayList arrayList = new ArrayList();
        for (CTrack ctrack : ((Composition) this).tracks) {
            if (ctrack != null && ctrack.getMediaType() == i16) {
                arrayList.add(ctrack);
            }
        }
        return arrayList;
    }

    @Override // com.tencent.tav.asset.Asset
    public MutableCompositionTrack trackWithTrackID(int i16) {
        for (CTrack ctrack : ((Composition) this).tracks) {
            if (ctrack != null && ctrack.getTrackID() == i16) {
                return ctrack;
            }
        }
        return null;
    }
}
