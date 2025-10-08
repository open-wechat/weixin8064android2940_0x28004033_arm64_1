package pq0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Storyline;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.CaptionSegment;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.ContentDescSegment;
import com.tencent.maas.moviecomposing.segments.EmoticonSegment;
import com.tencent.maas.moviecomposing.segments.FancyTextSegment;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import com.tencent.maas.moviecomposing.segments.MusicSegment;
import com.tencent.maas.moviecomposing.segments.NarrationSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.maas.moviecomposing.segments.TransitionSegment;
import com.tencent.maas.moviecomposing.segments.WhenWhereSegment;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import ph5.n0;

/* loaded from: classes6.dex */
public final class v {

    /* renamed from: a */
    public final Storyline f329853a;

    /* renamed from: b */
    public MJTime f329854b;

    /* renamed from: c */
    public final androidx.lifecycle.j0 f329855c;

    /* renamed from: d */
    public final WeakHashMap f329856d;

    /* renamed from: e */
    public List f329857e;

    /* renamed from: f */
    public final List f329858f;

    /* renamed from: g */
    public final List f329859g;

    /* renamed from: h */
    public final List f329860h;

    /* renamed from: i */
    public final List f329861i;

    public v(Storyline storyline) {
        kotlin.jvm.internal.o.g(storyline, "storyline");
        this.f329853a = storyline;
        MJTime ZeroTime = MJTime.ZeroTime;
        kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
        this.f329854b = ZeroTime;
        this.f329855c = new androidx.lifecycle.j0();
        this.f329856d = new WeakHashMap();
        this.f329857e = new ArrayList();
        this.f329858f = new ArrayList();
        this.f329859g = new ArrayList();
        this.f329860h = new ArrayList();
        this.f329861i = new ArrayList();
        h();
    }

    public final r a(Segment segment) {
        kotlin.jvm.internal.o.g(segment, "segment");
        switch (segment.C()) {
            case None:
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                return null;
            case Transition:
                return new j0((TransitionSegment) segment);
            case MovieClip:
                return new k((ClipSegment) segment);
            case VideoClip:
            default:
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                return null;
            case ImageClip:
                return new j((ClipSegment) segment);
            case MovieTitle:
                return new l((MovieTitleSegment) segment);
            case ContentDesc:
                return new d((ContentDescSegment) segment);
            case FancyText:
                return new h((FancyTextSegment) segment);
            case WhenWhere:
                return new k0((WhenWhereSegment) segment);
            case Emoticon:
                return new g((EmoticonSegment) segment);
            case Music:
                return new o((MusicSegment) segment);
            case Narration:
                return new q((NarrationSegment) segment);
            case Caption:
                return new b((CaptionSegment) segment);
        }
    }

    public final boolean b(MJID mjid) {
        return this.f329856d.get(mjid) != null;
    }

    public final MJTime c() {
        MJTime duration = this.f329853a.n().getDuration();
        kotlin.jvm.internal.o.f(duration, "getPresentationDuration(...)");
        return duration;
    }

    public final boolean d(r segmentVM) {
        kotlin.jvm.internal.o.g(segmentVM, "segmentVM");
        return ((ArrayList) this.f329858f).contains(segmentVM) && !e(segmentVM);
    }

    public final boolean e(r segmentVM) {
        kotlin.jvm.internal.o.g(segmentVM, "segmentVM");
        return this.f329857e.contains(segmentVM);
    }

    public final r f(MJTime time) {
        kotlin.jvm.internal.o.g(time, "time");
        double d16 = Double.MAX_VALUE;
        r rVar = null;
        for (r rVar2 : this.f329857e) {
            Segment segment = rVar2.f329847a;
            segment.getClass();
            Boolean boolValueOf = Boolean.FALSE;
            Timeline timelineD = segment.D();
            if (timelineD != null) {
                boolValueOf = Boolean.valueOf(segment.nativeIsClipSegment(timelineD, segment.f29972a.value()));
            }
            if (boolValueOf.booleanValue()) {
                MJTimeRange mJTimeRangeI = rVar2.i();
                if (mJTimeRangeI.containsTime(time)) {
                    return rVar2;
                }
                double dAbs = Math.abs(mJTimeRangeI.getStartTime().sub(time).toSeconds());
                if (dAbs < d16) {
                    rVar = rVar2;
                    d16 = dAbs;
                }
                double dAbs2 = Math.abs(mJTimeRangeI.getEndTime().sub(time).toSeconds());
                if (dAbs2 < d16) {
                    rVar = rVar2;
                    d16 = dAbs2;
                }
            }
        }
        return rVar;
    }

    public final r g(MJID mjid) {
        if (mjid == null) {
            return null;
        }
        return (r) this.f329856d.get(mjid);
    }

    public final void h() {
        r rVarA;
        ArrayList arrayList = (ArrayList) this.f329858f;
        arrayList.clear();
        ((ArrayList) this.f329857e).clear();
        ArrayList arrayList2 = (ArrayList) this.f329859g;
        arrayList2.clear();
        ArrayList arrayList3 = (ArrayList) this.f329861i;
        arrayList3.clear();
        ArrayList arrayList4 = (ArrayList) this.f329860h;
        arrayList4.clear();
        WeakHashMap weakHashMap = this.f329856d;
        weakHashMap.clear();
        Storyline storyline = this.f329853a;
        int iP = storyline.p();
        for (int i16 = 0; i16 < iP; i16++) {
            Segment segmentO = storyline.o(i16);
            if (segmentO != null && (rVarA = a(segmentO)) != null) {
                arrayList.add(rVarA);
                weakHashMap.put(rVarA.f329848b, rVarA);
            }
        }
        m2.j("StorylineViewModel", "AllSegmentVMs: " + arrayList, null);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : arrayList) {
            Segment segment = ((r) obj).f329847a;
            Boolean boolA = Boolean.FALSE;
            Timeline timeline = (Timeline) storyline.f29845a.get();
            if (timeline != null) {
                boolA = Storyline.a(storyline, segment, timeline);
            }
            if (boolA.booleanValue()) {
                arrayList5.add(obj);
            }
        }
        List listD0 = n0.D0(arrayList5, s.f329852d);
        m2.j("StorylineViewModel", "StorySegmentVMs before sort: " + arrayList5, null);
        m2.j("StorylineViewModel", "StorySegmentVMs after sort: " + listD0, null);
        ((ArrayList) this.f329857e).addAll(listD0);
        ArrayList arrayList6 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((r) next).f329849c == bg.m.Narration) {
                arrayList6.add(next);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        Iterator it5 = arrayList6.iterator();
        while (it5.hasNext()) {
            r rVar = (r) it5.next();
            q qVar = rVar instanceof q ? (q) rVar : null;
            if (qVar != null) {
                arrayList7.add(qVar);
            }
        }
        arrayList2.addAll(arrayList7);
        ArrayList arrayList8 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((r) obj2).f329849c == bg.m.Transition) {
                arrayList8.add(obj2);
            }
        }
        ArrayList arrayList9 = new ArrayList();
        Iterator it6 = arrayList8.iterator();
        while (it6.hasNext()) {
            r rVar2 = (r) it6.next();
            j0 j0Var = rVar2 instanceof j0 ? (j0) rVar2 : null;
            if (j0Var != null) {
                arrayList9.add(j0Var);
            }
        }
        arrayList3.addAll(arrayList9);
        ArrayList arrayList10 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (((r) obj3).f329849c == bg.m.Caption) {
                arrayList10.add(obj3);
            }
        }
        ArrayList arrayList11 = new ArrayList();
        Iterator it7 = arrayList10.iterator();
        while (it7.hasNext()) {
            r rVar3 = (r) it7.next();
            b bVar = rVar3 instanceof b ? (b) rVar3 : null;
            if (bVar != null) {
                arrayList11.add(bVar);
            }
        }
        arrayList4.addAll(arrayList11);
    }

    public final void i(boolean z16) {
        if (z16) {
            this.f329854b = c();
            return;
        }
        MJTime mJTimeC = c();
        if (this.f329854b.equalsTo(mJTimeC)) {
            return;
        }
        this.f329855c.postValue(mJTimeC);
        this.f329854b = c();
    }

    public String toString() {
        return this.f329853a.toString();
    }
}
