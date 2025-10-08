package com.tencent.maas.moviecomposing;

import com.facebook.jni.HybridData;
import com.tencent.maas.base.MJID;
import com.tencent.maas.base.Vec2;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.CaptionItem;
import com.tencent.maas.moviecomposing.segments.Segment;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes6.dex */
public class Timeline {

    /* renamed from: a */
    public final Storyline f29855a = new Storyline(this);

    /* renamed from: b */
    public final MJTime f29856b;

    /* renamed from: c */
    public final MJTime f29857c;
    private final HybridData mHybridData;

    private Timeline(HybridData hybridData, MJTime mJTime, MJTime mJTime2) {
        this.mHybridData = hybridData;
        this.f29856b = mJTime;
        this.f29857c = mJTime2;
    }

    private native String[] nativeAddPhotoVideoSegments(List<String> list, boolean z16);

    private native MJTime nativeAlignTimeToVideoFrameBoundary(MJTime mJTime, boolean z16);

    private native String nativeAnchorContentDescSegment(String str, String str2, boolean z16);

    private native String nativeAnchorEmoticonSegment(String str, int i16, int i17, MJTime mJTime, MJTime mJTime2);

    private native String nativeAnchorFancyTextSegment(String str, MJTime mJTime, MJTime mJTime2, boolean z16, boolean z17);

    private native String nativeAnchorMovieTitleSegment(String str, MJTime mJTime, MJTime mJTime2, boolean z16);

    private native String nativeAnchorMusicSegment(MJMusicInfo mJMusicInfo, String str, String str2, MJTime mJTime, MJTime mJTime2, boolean z16);

    private native String nativeAnchorNarrationSegment(String str, String str2, List<CaptionItem> list, String str3, MJTime mJTime);

    private native String nativeAnchorWhenWhereSegment(String str, MJTime mJTime, MJTime mJTime2, boolean z16);

    private native Vec2 nativeCalcPixelSize(int i16);

    private native String nativeFetchAIGCMetadata();

    private native AspectRatio nativeGetAspectRatioDesc();

    private native MJTime nativeGetDuration();

    private native double nativeGetFrameRateValue();

    private native Vec2 nativeGetPointSize();

    private native int nativeGetSegmentType(String str);

    private native TimelineMutation nativeGetTimelineMutation();

    private native SynthSpecWrapper nativeGetUpdatedSynthSpecForCommit(boolean z16);

    private native SynthSpecWrapper nativeGetUpdatedSynthSpecForOpen(MJTime mJTime);

    private native String nativeGetUserInfo(String str);

    private native double nativeGetVideoAspectRatio();

    private native MJTime nativeGetVideoFrameDuration();

    private native boolean nativeHasAnyMutation();

    private native String[] nativeInsertPhotoVideoSegments(List<String> list, MJTime mJTime, boolean z16);

    private native boolean nativeIsOSTenabled();

    private native boolean nativeIsTimeAlignedToVideoFrameBoundary(MJTime mJTime);

    private native void nativeMoveAnchoredSegment(String str, String str2, MJTime mJTime);

    private native void nativeMoveStorySegment(String str, String str2);

    private native void nativeRemoveSegment(String str);

    private native void nativeRemoveUserInfo(String str);

    private native void nativeSetIsOSTEnabled(boolean z16);

    private native void nativeSetUserInfo(String str, String str2);

    private native String[] nativeSplitSegment(String str, MJTime mJTime, boolean z16);

    private native ByteBuffer nativeToBinaryBuffer();

    private native String nativeToJSONString();

    private native void nativeUpdateAspectRatio(AspectRatio aspectRatio);

    public ByteBuffer A() {
        return nativeToBinaryBuffer();
    }

    public String B() {
        return nativeToJSONString();
    }

    public void C(AspectRatio aspectRatio) {
        nativeUpdateAspectRatio(aspectRatio);
    }

    public MJTime a(MJTime mJTime) {
        return nativeAlignTimeToVideoFrameBoundary(mJTime, false);
    }

    public MJTime b(MJTime mJTime) {
        return nativeAlignTimeToVideoFrameBoundary(mJTime, true);
    }

    public MJID c(String str, MJID mjid, boolean z16) {
        return MJID.of(nativeAnchorContentDescSegment(str, mjid.value(), z16));
    }

    public MJID d(String str, b bVar, zf.c cVar, MJTime mJTime, MJTime mJTime2) {
        return MJID.of(nativeAnchorEmoticonSegment(str, bVar.f29905d, cVar.f444482d, mJTime, mJTime2));
    }

    public MJID e(String str, MJTime mJTime, MJTime mJTime2, boolean z16, boolean z17) {
        return MJID.of(nativeAnchorFancyTextSegment(str, mJTime, mJTime2, z16, z17));
    }

    public MJID f(String str, MJTime mJTime, MJTime mJTime2, boolean z16) {
        return MJID.of(nativeAnchorMovieTitleSegment(str, mJTime, mJTime2, z16));
    }

    public MJID g(MJMusicInfo mJMusicInfo, String str, String str2, MJTime mJTime, MJTime mJTime2, boolean z16) {
        if (mJMusicInfo == null || str == null) {
            return null;
        }
        return MJID.of(nativeAnchorMusicSegment(mJMusicInfo, str, str2, mJTime, mJTime2, z16));
    }

    public MJID h(String str, String str2, List list, String str3, MJTime mJTime) {
        if (str == null) {
            return null;
        }
        return MJID.of(nativeAnchorNarrationSegment(str, str2, list, str3, mJTime));
    }

    public MJID i(String str, MJTime mJTime, MJTime mJTime2, boolean z16) {
        return MJID.of(nativeAnchorWhenWhereSegment(str, mJTime, mJTime2, z16));
    }

    public String j() {
        return nativeFetchAIGCMetadata();
    }

    public AspectRatio k() {
        return nativeGetAspectRatioDesc();
    }

    public MJTime l() {
        return nativeGetDuration();
    }

    public Segment m(MJID mjid) {
        bg.m mVar;
        if (mjid == null) {
            return null;
        }
        int iNativeGetSegmentType = nativeGetSegmentType(mjid.value());
        bg.m[] mVarArrValues = bg.m.values();
        int length = mVarArrValues.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                mVar = bg.m.None;
                break;
            }
            mVar = mVarArrValues[i16];
            if (mVar.f15192d == iNativeGetSegmentType) {
                break;
            }
            i16++;
        }
        return bg.k.a(mVar, mjid.value(), this);
    }

    public SynthSpecWrapper n(boolean z16) {
        return nativeGetUpdatedSynthSpecForCommit(z16);
    }

    public native String nativeAnchorCaptionSegment(String str, MJTime mJTime, MJTime mJTime2, boolean z16);

    public SynthSpecWrapper o(MJTime mJTime) {
        return nativeGetUpdatedSynthSpecForOpen(mJTime);
    }

    public String p(String str) {
        return nativeGetUserInfo(str);
    }

    public double q() {
        return nativeGetVideoAspectRatio();
    }

    public boolean r() {
        return nativeHasAnyMutation();
    }

    public MJID[] s(List list, MJTime mJTime, boolean z16) {
        String[] strArrNativeInsertPhotoVideoSegments = nativeInsertPhotoVideoSegments(list, mJTime, z16);
        if (strArrNativeInsertPhotoVideoSegments == null) {
            return new MJID[0];
        }
        MJID[] mjidArr = new MJID[strArrNativeInsertPhotoVideoSegments.length];
        for (int i16 = 0; i16 < strArrNativeInsertPhotoVideoSegments.length; i16++) {
            mjidArr[i16] = MJID.of(strArrNativeInsertPhotoVideoSegments[i16]);
        }
        return mjidArr;
    }

    public boolean t(MJTime mJTime) {
        return nativeIsTimeAlignedToVideoFrameBoundary(mJTime);
    }

    public void u(MJID mjid, MJID mjid2, MJTime mJTime) {
        if (mjid2 == null) {
            nativeMoveAnchoredSegment(mjid.value(), null, mJTime);
        } else {
            nativeMoveAnchoredSegment(mjid.value(), mjid2.value(), mJTime);
        }
    }

    public void v(MJID mjid, MJID mjid2) {
        if (mjid2 == null) {
            nativeMoveStorySegment(mjid.value(), null);
        } else {
            nativeMoveStorySegment(mjid.value(), mjid2.value());
        }
    }

    public void w(MJID mjid) {
        nativeRemoveSegment(mjid.value());
    }

    public TimelineMutation x() {
        if (nativeHasAnyMutation()) {
            return nativeGetTimelineMutation();
        }
        return null;
    }

    public void y(String str, String str2) {
        nativeSetUserInfo(str, str2);
    }

    public MJID[] z(MJID mjid, MJTime mJTime, boolean z16) {
        String[] strArrNativeSplitSegment = nativeSplitSegment(mjid.value(), mJTime, z16);
        if (strArrNativeSplitSegment == null) {
            return new MJID[0];
        }
        MJID[] mjidArr = new MJID[strArrNativeSplitSegment.length];
        for (int i16 = 0; i16 < strArrNativeSplitSegment.length; i16++) {
            mjidArr[i16] = MJID.of(strArrNativeSplitSegment[i16]);
        }
        return mjidArr;
    }
}
