package ei3;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes13.dex */
public final class s {

    /* renamed from: a */
    public final boolean f221678a;

    /* renamed from: b */
    public final AudioCacheInfo f221679b;

    /* renamed from: c */
    public final ArrayList f221680c;

    /* renamed from: d */
    public final ArrayList f221681d;

    /* renamed from: e */
    public final float[] f221682e;

    /* renamed from: f */
    public final int f221683f;

    /* renamed from: g */
    public final int f221684g;

    /* renamed from: h */
    public final ArrayList f221685h;

    /* renamed from: i */
    public final String f221686i;

    /* renamed from: j */
    public final float[] f221687j;

    public s(boolean z16, AudioCacheInfo audioCacheInfo, ArrayList editItems, ArrayList editData, float[] drawingRect, int i16, int i17, ArrayList fakeImagesList, String str, float[] validRect) {
        kotlin.jvm.internal.o.g(editItems, "editItems");
        kotlin.jvm.internal.o.g(editData, "editData");
        kotlin.jvm.internal.o.g(drawingRect, "drawingRect");
        kotlin.jvm.internal.o.g(fakeImagesList, "fakeImagesList");
        kotlin.jvm.internal.o.g(validRect, "validRect");
        this.f221678a = z16;
        this.f221679b = audioCacheInfo;
        this.f221680c = editItems;
        this.f221681d = editData;
        this.f221682e = drawingRect;
        this.f221683f = i16;
        this.f221684g = i17;
        this.f221685h = fakeImagesList;
        this.f221686i = str;
        this.f221687j = validRect;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ei3.r a(com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r27, fn0.b r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ei3.s.a(com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider, fn0.b, boolean):ei3.r");
    }

    /* JADX WARN: Code restructure failed: missing block: B:144:0x0133, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ei3.r b(java.lang.String r18, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r19, ei3.r r20) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ei3.s.b(java.lang.String, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider, ei3.r):ei3.r");
    }

    public String toString() {
        return "RemuxMediaEditConfig(muteOrigin=" + this.f221678a + ", audioCacheInfo=" + this.f221679b + ", editItems=" + this.f221680c + ", drawingRect=" + Arrays.toString(this.f221682e) + ", reMuxStartTimeMs=" + this.f221683f + ", reMuxEndTimeMs=" + this.f221684g + ')';
    }

    public /* synthetic */ s(boolean z16, AudioCacheInfo audioCacheInfo, ArrayList arrayList, ArrayList arrayList2, float[] fArr, int i16, int i17, ArrayList arrayList3, String str, float[] fArr2, int i18, kotlin.jvm.internal.i iVar) {
        this((i18 & 1) != 0 ? false : z16, (i18 & 2) != 0 ? null : audioCacheInfo, (i18 & 4) != 0 ? new ArrayList() : arrayList, (i18 & 8) != 0 ? new ArrayList() : arrayList2, (i18 & 16) != 0 ? new float[]{0.0f, 0.0f, 0.0f, 0.0f} : fArr, (i18 & 32) != 0 ? 0 : i16, (i18 & 64) != 0 ? 0 : i17, (i18 & 128) != 0 ? new ArrayList() : arrayList3, (i18 & 256) != 0 ? null : str, fArr2);
    }
}
