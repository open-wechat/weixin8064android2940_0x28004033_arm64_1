package xs0;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f427454d;

    /* renamed from: e */
    public /* synthetic */ Object f427455e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c f427456f;

    /* renamed from: g */
    public final /* synthetic */ String f427457g;

    /* renamed from: h */
    public final /* synthetic */ b2 f427458h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c cVar, String str, b2 b2Var, Continuation continuation) {
        super(2, continuation);
        this.f427456f = cVar;
        this.f427457g = str;
        this.f427458h = b2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r1 r1Var = new r1(this.f427456f, this.f427457g, this.f427458h, continuation);
        r1Var.f427455e = obj;
        return r1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.x0 x0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f427454d;
        b2 b2Var = this.f427458h;
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c cVar = this.f427456f;
        String str = this.f427457g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0Var = (kotlinx.coroutines.x0) this.f427455e;
            if (cVar != null) {
                ((com.tencent.mm.plugin.recordvideo.ui.editor.music.component.e1) cVar).a(new jk3.g(0.0f), str);
            }
            Activity context = b2Var.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            os0.l lVar = (os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class);
            this.f427455e = x0Var;
            this.f427454d = 1;
            obj = ((MaasSdkUIC) lVar).U3(str, true, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            x0Var = (kotlinx.coroutines.x0) this.f427455e;
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.flow.j jVar = (kotlinx.coroutines.flow.j) obj;
        if (jVar != null) {
            kotlinx.coroutines.flow.m0 m0Var = new kotlinx.coroutines.flow.m0(new kotlinx.coroutines.flow.h0(jVar, new o1(b2Var, str, cVar, null)), new p1(cVar, str, null));
            q1 q1Var = new q1(cVar, str);
            this.f427455e = x0Var;
            this.f427454d = 2;
            if (m0Var.a(q1Var, this) == aVar) {
                return aVar;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Template.TemplateControlUIC", "recreateWithMusicID return null, musicId:" + str, null);
            if (cVar != null) {
                ((com.tencent.mm.plugin.recordvideo.ui.editor.music.component.e1) cVar).a(new jk3.e(null, 1, null), str);
            }
        }
        return oh5.f0.f319900a;
    }
}
