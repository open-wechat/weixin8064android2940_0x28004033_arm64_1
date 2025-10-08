package eb3;

import com.tencent.mm.plugin.mv.ui.widget.MvTracksEditView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.f72;
import wq4.i72;
import wq4.k72;
import wq4.lh4;

/* loaded from: classes10.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f220106d;

    /* renamed from: e */
    public final /* synthetic */ lh4 f220107e;

    /* renamed from: f */
    public final /* synthetic */ n f220108f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(lh4 lh4Var, n nVar, Continuation continuation) {
        super(2, continuation);
        this.f220107e = lh4Var;
        this.f220108f = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f220107e, this.f220108f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        i72 i72Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f220106d;
        n nVar = this.f220108f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o0 o0Var = p1.f293216c;
            i iVar = new i(nVar, null);
            this.f220106d = 1;
            obj = kotlinx.coroutines.l.g(o0Var, iVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List tracks = (List) obj;
        f72 f72Var = (f72) this.f220107e.getCustom(5);
        Long l16 = (f72Var == null || (i72Var = (i72) f72Var.getCustom(1)) == null) ? null : new Long(i72Var.getInteger(14));
        if (l16 == null) {
            throw new IllegalStateException("Couldn't get the duration of song".toString());
        }
        MvTracksEditView mvTracksEditView = nVar.f220115d;
        if (mvTracksEditView == null) {
            kotlin.jvm.internal.o.o("tracksEditView");
            throw null;
        }
        long jLongValue = l16.longValue();
        kotlin.jvm.internal.o.g(tracks, "tracks");
        m2.j("MicroMsg.MvTracksEditView", "update: " + tracks.size() + " tracks, songDuration=" + jLongValue + ", thumbDuration=" + (mvTracksEditView.f143192f / mvTracksEditView.getWidthPerMills()), null);
        mvTracksEditView.f143196m = tracks;
        mvTracksEditView.f143207x = jLongValue;
        mvTracksEditView.f143204u.f288197o = jLongValue;
        mvTracksEditView.b();
        mvTracksEditView.f143203t.a(mvTracksEditView.f143208y);
        mvTracksEditView.e();
        mvTracksEditView.f143206w.f288169q.clear();
        mvTracksEditView.f143191e.setVisibility(0);
        mvTracksEditView.f143190d.C0();
        mvTracksEditView.f143193g.notifyDataSetChanged();
        int i17 = 0;
        for (Object obj2 : tracks) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            MvTracksEditView mvTracksEditView2 = nVar.f220115d;
            if (mvTracksEditView2 == null) {
                kotlin.jvm.internal.o.o("tracksEditView");
                throw null;
            }
            LinkedList linkedList = nVar.f220119h;
            if (linkedList == null) {
                kotlin.jvm.internal.o.o("trackList");
                throw null;
            }
            String string = ((k72) linkedList.get(i17)).getString(10);
            mvTracksEditView2.c(i17, !(string == null || string.length() == 0));
            i17 = i18;
        }
        return f0.f319900a;
    }
}
