package com.tencent.mm.plugin.finder.member.preview;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.component.UIComponent;
import fk2.f3;
import java.util.HashSet;
import java.util.LinkedList;
import wq4.al2;
import wq4.jn0;
import wq4.wm6;

/* loaded from: classes2.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f114349d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ al2 f114350e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(b0 b0Var, al2 al2Var) {
        super(1);
        this.f114349d = b0Var;
        this.f114350e = al2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList<FinderObject> linkedList;
        LinkedList<FinderObject> linkedList2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        b0 b0Var = this.f114349d;
        if (fVar != null && fVar.f66520a == 0 && fVar.f66521b == 0) {
            wm6 wm6Var = ((jn0) fVar.f66523d).f402551i;
            al2 al2Var = this.f114350e;
            if (wm6Var != null && (linkedList2 = wm6Var.f413547e) != null) {
                for (FinderObject finderObject : linkedList2) {
                    bv4.m mVarC = bv4.n0.c(f3.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    kotlin.jvm.internal.o.d(finderObject);
                    ((f3) mVarC).se(finderObject, al2Var.getInteger(5), null);
                }
            }
            wm6 wm6Var2 = ((jn0) fVar.f66523d).f402551i;
            if (wm6Var2 != null && (linkedList = wm6Var2.f413549g) != null) {
                for (FinderObject finderObject2 : linkedList) {
                    bv4.m mVarC2 = bv4.n0.c(f3.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    kotlin.jvm.internal.o.d(finderObject2);
                    ((f3) mVarC2).se(finderObject2, al2Var.getInteger(5), null);
                }
            }
            com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
            b0Var.f228684d = fVar2;
            AppCompatActivity activity = b0Var.getActivity();
            MMFinderUI mMFinderUI = activity instanceof MMFinderUI ? (MMFinderUI) activity : null;
            HashSet<UIComponent> uiComponents = mMFinderUI != null ? mMFinderUI.getUiComponents() : null;
            if (uiComponents != null) {
                for (UIComponent uIComponent : uiComponents) {
                    ff2.j jVar = uIComponent instanceof ff2.j ? (ff2.j) uIComponent : null;
                    if (jVar != null) {
                        jVar.E3(fVar2);
                    }
                }
            }
            ff2.f.f228669a.f(b0Var.U, fVar);
        } else {
            int i16 = fVar != null ? fVar.f66521b : 0;
            String str = fVar != null ? fVar.f66522c : null;
            if (str == null) {
                str = "";
            }
            AppCompatActivity activity2 = b0Var.getActivity();
            MMFinderUI mMFinderUI2 = activity2 instanceof MMFinderUI ? (MMFinderUI) activity2 : null;
            HashSet<UIComponent> uiComponents2 = mMFinderUI2 != null ? mMFinderUI2.getUiComponents() : null;
            if (uiComponents2 != null) {
                for (UIComponent uIComponent2 : uiComponents2) {
                    ff2.j jVar2 = uIComponent2 instanceof ff2.j ? (ff2.j) uIComponent2 : null;
                    if (jVar2 != null) {
                        jVar2.D3(i16, str);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
