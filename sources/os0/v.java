package os0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import ls0.l7;

/* loaded from: classes6.dex */
public final class v implements d {

    /* renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.z f322057d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f322058e;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f322060g;

    /* renamed from: a, reason: collision with root package name */
    public final List f322054a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public List f322055b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public List f322056c = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public di5.a f322059f = q.f322004d;

    public v(MaasSdkUIC maasSdkUIC) {
        this.f322060g = maasSdkUIC;
    }

    public static final void a(v vVar, di5.l lVar, MJError mJError) {
        vVar.getClass();
        StringBuilder sb6 = new StringBuilder("onEndSegmentClipComplete ");
        sb6.append(mJError != null ? mJError.message : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MJSegmentClipBehaviorHolder", sb6.toString(), null);
        if (lVar != null) {
            lVar.invoke(mJError);
        }
        MaasSdkUIC maasSdkUIC = vVar.f322060g;
        kotlinx.coroutines.l.d(maasSdkUIC.getMainScope(), null, null, new s(maasSdkUIC, null), 3, null);
        ms0.h hVar = ms0.j.f306504l;
        if (hVar != null) {
            if (hVar.f306489c == null) {
                hVar.f306489c = 0;
            }
            ((ArrayList) ms0.j.f306505m).add(hVar);
        }
        ms0.j.f306504l = null;
    }

    public final boolean b(jb0.y yVar) {
        if (yVar == null) {
            return false;
        }
        long j16 = yVar.f279026d;
        return j16 > 0 && j16 > yVar.f279025c;
    }

    public final GalleryItem$MediaItem c(String str, List list) {
        Object obj = null;
        if (x8.K0(str)) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (kotlin.jvm.internal.o.b(((GalleryItem$MediaItem) next).f130043d, str)) {
                obj = next;
                break;
            }
        }
        return (GalleryItem$MediaItem) obj;
    }

    public final int d(jb0.y yVar) {
        Object objM311constructorimpl;
        Object objM311constructorimpl2;
        MJTime duration;
        if (!this.f322058e) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MJSegmentClipBehaviorHolder", "updateClipSegmentPlayRange: not doingSegmentClip", null);
            return -1;
        }
        Iterator it = this.f322056c.iterator();
        boolean z16 = false;
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (kotlin.jvm.internal.o.b(((com.tencent.maas.instamovie.a) it.next()).f29615a, yVar.f279023a)) {
                break;
            }
            i16++;
        }
        com.tencent.maas.instamovie.a aVar = i16 >= 0 ? (com.tencent.maas.instamovie.a) ph5.n0.Y(this.f322056c, i16) : null;
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MJSegmentClipBehaviorHolder", "onSegmentClipTimeRangeUpdateComplete: failed, " + yVar.f279024b, null);
            return -1;
        }
        MJTimeRange mJTimeRangeB = aVar.b();
        if (!((mJTimeRangeB == null || mJTimeRangeB.isValid()) ? false : true)) {
            MJTimeRange mJTimeRangeA = aVar.a();
            if (mJTimeRangeA != null && !mJTimeRangeA.isValid()) {
                z16 = true;
            }
            if (!z16) {
                MJTime mJTimeFromMilliseconds = MJTime.fromMilliseconds((long) yVar.f279028f);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    MJTimeRange mJTimeRangeB2 = aVar.b();
                    objM311constructorimpl = Result.m311constructorimpl(mJTimeRangeB2 != null ? mJTimeRangeB2.getStartTime() : null);
                } catch (Throwable th6) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                }
                Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
                if (thM314exceptionOrNullimpl != null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MaasFuncUtils", "safeGetValue: err=" + thM314exceptionOrNullimpl.getMessage(), null);
                    objM311constructorimpl = null;
                }
                MJTime mJTimeFromSeconds = (MJTime) objM311constructorimpl;
                if (mJTimeFromSeconds == null) {
                    mJTimeFromSeconds = MJTime.fromSeconds(0.0d);
                }
                MJTime mJTimeAdd = mJTimeFromSeconds.add(mJTimeFromMilliseconds);
                try {
                    MJTimeRange mJTimeRangeA2 = aVar.a();
                    objM311constructorimpl2 = Result.m311constructorimpl((mJTimeRangeA2 == null || (duration = mJTimeRangeA2.getDuration()) == null) ? null : Double.valueOf(duration.toSeconds()));
                } catch (Throwable th7) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM311constructorimpl2 = Result.m311constructorimpl(ResultKt.createFailure(th7));
                }
                Throwable thM314exceptionOrNullimpl2 = Result.m314exceptionOrNullimpl(objM311constructorimpl2);
                if (thM314exceptionOrNullimpl2 != null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MaasFuncUtils", "safeGetValue: err=" + thM314exceptionOrNullimpl2.getMessage(), null);
                    objM311constructorimpl2 = null;
                }
                Double d16 = (Double) objM311constructorimpl2;
                double dDoubleValue = d16 != null ? d16.doubleValue() : 0.0d;
                MJTimeRange mJTimeRangeFromSecondsStartTimeDuration = MJTimeRange.fromSecondsStartTimeDuration(mJTimeAdd.toSeconds(), dDoubleValue);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MJSegmentClipBehaviorHolder", "updateClipSegmentPlayRange:" + aVar.f29615a + ", startSecond:" + mJTimeAdd.toSeconds() + ", durationSecond:" + dDoubleValue, null);
                MaasSdkUIC maasSdkUIC = this.f322060g;
                kotlinx.coroutines.l.d(maasSdkUIC.getMainScope(), null, null, new u(maasSdkUIC, mJTimeAdd, mJTimeRangeFromSecondsStartTimeDuration, null), 3, null);
                return i16;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MJSegmentClipBehaviorHolder", "updateClipSegmentPlayRange: failed, time invalid", null);
        return -1;
    }

    public void e() {
        List<com.tencent.maas.instamovie.a> storylineClipSegments;
        Object next;
        MJTime endTime;
        MJTime startTime;
        MJTime duration;
        l7 l7Var = this.f322060g.f65677d;
        if (l7Var != null) {
            storylineClipSegments = l7Var.f299793a.getStorylineClipSegments();
            kotlin.jvm.internal.o.f(storylineClipSegments, "getStorylineClipSegments(...)");
        } else {
            storylineClipSegments = ph5.p0.f327427d;
        }
        if (storylineClipSegments.isEmpty()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MJSegmentClipBehaviorHolder", "updateMJClipSegment: data size:" + ((ArrayList) this.f322055b).size() + ", mj size" + storylineClipSegments.size(), null);
        Iterator it = ((ArrayList) this.f322055b).iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next2 = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            jb0.y yVar = (jb0.y) next2;
            Iterator it5 = storylineClipSegments.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it5.next();
                    if (kotlin.jvm.internal.o.b(((com.tencent.maas.instamovie.a) next).f29615a, yVar.f279023a)) {
                        break;
                    }
                }
            }
            com.tencent.maas.instamovie.a aVar = (com.tencent.maas.instamovie.a) next;
            if (aVar != null) {
                MJTimeRange mJTimeRangeA = aVar.a();
                double d16 = yVar.f279028f / 1000.0d;
                MJTimeRange mJTimeRangeA2 = aVar.a();
                MJTimeRange mJTimeRangeFromSecondsStartTimeDuration = MJTimeRange.fromSecondsStartTimeDuration(d16, (mJTimeRangeA2 == null || (duration = mJTimeRangeA2.getDuration()) == null) ? 0.0d : duration.toSeconds());
                MJMovieSession mJMovieSession = (MJMovieSession) aVar.f29616b.get();
                if (mJMovieSession != null) {
                    mJMovieSession.setSegmentTimeRangeInClip(aVar.f29615a, mJTimeRangeFromSecondsStartTimeDuration);
                }
                if (mJTimeRangeA != null && (startTime = mJTimeRangeA.getStartTime()) != null) {
                    startTime.toSeconds();
                }
                if (mJTimeRangeA != null && (endTime = mJTimeRangeA.getEndTime()) != null) {
                    endTime.toSeconds();
                }
                mJTimeRangeFromSecondsStartTimeDuration.getStartTime().toSeconds();
                mJTimeRangeFromSecondsStartTimeDuration.getEndTime().toSeconds();
            }
            i16 = i17;
        }
        ms0.h hVar = ms0.j.f306504l;
        if ((hVar != null ? hVar.f306489c : null) != null || hVar == null) {
            return;
        }
        hVar.f306489c = 1;
    }
}
