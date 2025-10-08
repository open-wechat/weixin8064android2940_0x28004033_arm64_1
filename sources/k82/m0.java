package k82;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftPreviewView;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import pp2.f5;
import qb2.d4;
import qb2.w6;
import wq4.o32;
import wq4.s56;

/* loaded from: classes3.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f287207d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f287208e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e1 f287209f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s56 f287210g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o0 f287211h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(l0 l0Var, e1 e1Var, s56 s56Var, o0 o0Var, Continuation continuation) {
        super(2, continuation);
        this.f287208e = l0Var;
        this.f287209f = e1Var;
        this.f287210g = s56Var;
        this.f287211h = o0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f287208e, this.f287209f, this.f287210g, this.f287211h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ImageView imageView;
        TextView textView;
        FinderLiveGiftPreviewView finderLiveGiftPreviewView;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f287207d;
        s56 s56Var = this.f287210g;
        e1 e1Var = this.f287209f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d4 d4Var = d4.f334257a;
            Context context = this.f287208e.itemView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            z52.h hVar = e1Var.f287141h;
            this.f287207d = 1;
            obj = d4Var.r(context, hVar, s56Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((o32) obj) != null) {
            e1Var.f287141h.field_switchSkinInfo.set(2, s56Var.getString(0));
            Map map = w6.f335066d;
            if (map.containsKey(e1Var.f287141h.field_rewardProductId)) {
                z52.h hVar2 = e1Var.f287141h;
                map.put(hVar2.field_rewardProductId, hVar2);
            }
            Map map2 = w6.f335073k;
            if (map2.containsKey(e1Var.f287141h.field_rewardProductId)) {
                z52.h hVar3 = e1Var.f287141h;
                map2.put(hVar3.field_rewardProductId, hVar3);
            }
            ((v4) bv4.n0.c(v4.class)).Wc().O0(e1Var.f287141h);
            ViewGroup viewGroup = e1Var.f287143j;
            if (viewGroup != null && (finderLiveGiftPreviewView = (FinderLiveGiftPreviewView) viewGroup.findViewById(R.id.f2v)) != null) {
                finderLiveGiftPreviewView.b(finderLiveGiftPreviewView.f109584p, finderLiveGiftPreviewView.f109583o);
            }
            ViewGroup viewGroup2 = e1Var.f287143j;
            if (viewGroup2 != null && (textView = (TextView) viewGroup2.findViewById(R.id.f41209f30)) != null) {
                textView.setText(String.valueOf(e1Var.f287141h.R0()));
            }
            ViewGroup viewGroup3 = e1Var.f287143j;
            if (viewGroup3 != null && (imageView = (ImageView) viewGroup3.findViewById(R.id.f3o)) != null) {
                ((gj0.b) new m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(e1Var.f287141h.V0(), f40.f119622f))).c(imageView);
            }
            o0 o0Var = this.f287211h;
            Object obj2 = o0Var.f287218d.get(o0Var.f287219e);
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            e1.c(e1Var, (s56) obj2);
        }
        return oh5.f0.f319900a;
    }
}
