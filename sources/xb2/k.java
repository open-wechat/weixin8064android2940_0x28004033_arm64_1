package xb2;

import com.tencent.mm.plugin.finder.live.view.GuideSquareLivingCardView;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;
import ph5.n0;
import v72.o1;
import wq4.o22;
import wq4.p22;
import y00.i0;

/* loaded from: classes3.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f422187d;

    public k(p pVar) {
        this.f422187d = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderObject finderObject;
        i0 i0VarW;
        FinderObject finderObject2;
        i0 i0VarW2;
        FinderObject finderObject3;
        i0 i0VarW3;
        p pVar = this.f422187d;
        p22 p22Var = pVar.f422204s;
        if (p22Var != null) {
            LinkedList card_list = p22Var.f407000h;
            kotlin.jvm.internal.o.f(card_list, "card_list");
            o22 o22Var = (o22) n0.Y(card_list, 0);
            if (o22Var != null && (finderObject3 = (FinderObject) o22Var.getCustom(2)) != null && (i0VarW3 = pVar.w()) != null) {
                o1 o1Var = pVar.f422200o;
                if (o1Var == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                GuideSquareLivingCardView liveOne = o1Var.f379917g;
                kotlin.jvm.internal.o.f(liveOne, "liveOne");
                i0.b(i0VarW3, finderObject3, liveOne, null, null, null, false, 60, null);
            }
            kotlin.jvm.internal.o.f(card_list, "card_list");
            o22 o22Var2 = (o22) n0.Y(card_list, 1);
            if (o22Var2 != null && (finderObject2 = (FinderObject) o22Var2.getCustom(2)) != null && (i0VarW2 = pVar.w()) != null) {
                o1 o1Var2 = pVar.f422200o;
                if (o1Var2 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                GuideSquareLivingCardView liveTwo = o1Var2.f379919i;
                kotlin.jvm.internal.o.f(liveTwo, "liveTwo");
                i0.b(i0VarW2, finderObject2, liveTwo, null, null, null, false, 60, null);
            }
            kotlin.jvm.internal.o.f(card_list, "card_list");
            o22 o22Var3 = (o22) n0.Y(card_list, 2);
            if (o22Var3 == null || (finderObject = (FinderObject) o22Var3.getCustom(2)) == null || (i0VarW = pVar.w()) == null) {
                return;
            }
            o1 o1Var3 = pVar.f422200o;
            if (o1Var3 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            GuideSquareLivingCardView liveThree = o1Var3.f379918h;
            kotlin.jvm.internal.o.f(liveThree, "liveThree");
            i0.b(i0VarW, finderObject, liveThree, null, null, null, false, 60, null);
        }
    }
}
