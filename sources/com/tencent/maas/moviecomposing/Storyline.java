package com.tencent.maas.moviecomposing;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import com.tencent.maas.moviecomposing.segments.MusicSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class Storyline {

    /* renamed from: a */
    public final WeakReference f29845a;

    public Storyline(Timeline timeline) {
        this.f29845a = new WeakReference(timeline);
    }

    public static Boolean a(Storyline storyline, Segment segment, Timeline timeline) {
        storyline.getClass();
        return Boolean.valueOf(storyline.nativeContainsStorySegment(timeline, segment.f29972a.value()));
    }

    public static Integer b(Storyline storyline, Segment segment, Timeline timeline) {
        storyline.getClass();
        return Integer.valueOf(storyline.nativeGetSegmentIndexByID(timeline, segment.f29972a.value()));
    }

    public static /* synthetic */ MJTimeRange d(Storyline storyline, Timeline timeline) {
        MJTimeRange mJTimeRangeNativeGetPresentationTimeRange = storyline.nativeGetPresentationTimeRange(timeline);
        return mJTimeRangeNativeGetPresentationTimeRange == null ? MJTimeRange.ZeroTimeRange : mJTimeRangeNativeGetPresentationTimeRange;
    }

    public static /* synthetic */ MusicSegment f(Storyline storyline, Timeline timeline) {
        return (MusicSegment) bg.k.a(bg.m.Music, storyline.nativeGetMusicSegmentID(timeline), timeline);
    }

    public static /* synthetic */ MovieTitleSegment i(Storyline storyline, Timeline timeline) {
        return (MovieTitleSegment) bg.k.a(bg.m.MovieTitle, storyline.nativeGetMovieTitleSegmentID(timeline), timeline);
    }

    public static /* synthetic */ Segment[] j(Storyline storyline, Segment[] segmentArr, Timeline timeline) {
        String[] strArrNativeGetAllStorySegmentIDs = storyline.nativeGetAllStorySegmentIDs(timeline);
        if (strArrNativeGetAllStorySegmentIDs != null) {
            segmentArr = new Segment[strArrNativeGetAllStorySegmentIDs.length];
            for (int i16 = 0; i16 < strArrNativeGetAllStorySegmentIDs.length; i16++) {
                segmentArr[i16] = timeline.m(MJID.of(strArrNativeGetAllStorySegmentIDs[i16]));
            }
        }
        return segmentArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean nativeCheckIfHasDifferentClipSegment(Timeline timeline, String str);

    private native boolean nativeContainsStorySegment(Timeline timeline, String str);

    private native String[] nativeGetAllStorySegmentIDs(Timeline timeline);

    private native String[] nativeGetAllTransitionSegmentIDs(Timeline timeline);

    private native String nativeGetMovieTitleSegmentID(Timeline timeline);

    private native String nativeGetMusicSegmentID(Timeline timeline);

    private native String nativeGetNextContentSegmentID(Timeline timeline, String str);

    private native MJTimeRange nativeGetPresentationTimeRange(Timeline timeline);

    private native String nativeGetSegmentIDByIndex(Timeline timeline, int i16);

    private native int nativeGetSegmentIndexByID(Timeline timeline, String str);

    public native int nativeGetSegmentSize(Timeline timeline);

    private native String nativeGetStorySegmentIDByTime(Timeline timeline, MJTime mJTime);

    public native boolean nativeHasMovieTitleSegment(Timeline timeline);

    private native boolean nativeHasMusicSegment(Timeline timeline);

    public final Object k(Object obj, o0.a aVar) {
        Timeline timeline = (Timeline) this.f29845a.get();
        return timeline != null ? aVar.apply(timeline) : obj;
    }

    public Segment[] l() {
        final Segment[] segmentArr = new Segment[0];
        return (Segment[]) k(segmentArr, new o0.a() { // from class: com.tencent.maas.moviecomposing.Storyline$$c
            @Override // o0.a
            public final Object apply(Object obj) {
                return Storyline.j(this.f29849a, segmentArr, (Timeline) obj);
            }
        });
    }

    public MusicSegment m() {
        return (MusicSegment) k(null, new o0.a() { // from class: com.tencent.maas.moviecomposing.Storyline$$a
            @Override // o0.a
            public final Object apply(Object obj) {
                return Storyline.f(this.f29846a, (Timeline) obj);
            }
        });
    }

    public MJTimeRange n() {
        MJTimeRange mJTimeRange = MJTimeRange.ZeroTimeRange;
        Timeline timeline = (Timeline) this.f29845a.get();
        return timeline != null ? d(this, timeline) : mJTimeRange;
    }

    public Segment o(final int i16) {
        return (Segment) k(null, new o0.a() { // from class: com.tencent.maas.moviecomposing.Storyline$$b
            @Override // o0.a
            public final Object apply(Object obj) {
                Timeline timeline = (Timeline) obj;
                return timeline.m(MJID.of(this.f29847a.nativeGetSegmentIDByIndex(timeline, i16)));
            }
        });
    }

    public int p() {
        Timeline timeline = (Timeline) this.f29845a.get();
        return (timeline != null ? Integer.valueOf(nativeGetSegmentSize(timeline)) : 0).intValue();
    }
}
