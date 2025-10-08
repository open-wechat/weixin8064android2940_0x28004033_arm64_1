package androidx.compose.ui.platform;

import android.content.ClipDescription;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.core.provider.TypeModifier;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class b0 extends AccessibilityNodeProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f6196a;

    public b0(x xVar) {
        this.f6196a = xVar;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public void addExtraDataToAccessibilityNodeInfo(int i16, AccessibilityNodeInfo info, String extraDataKey, Bundle bundle) {
        u2.x xVar;
        String str;
        int i17;
        z1.g gVar;
        RectF rectF;
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(extraDataKey, "extraDataKey");
        x xVar2 = this.f6196a;
        z3 z3Var = (z3) xVar2.g().get(Integer.valueOf(i16));
        if (z3Var == null || (xVar = z3Var.f6526a) == null) {
            return;
        }
        String strH = xVar2.h(xVar);
        u2.n0 n0Var = u2.j.f369051a;
        u2.k kVar = xVar.f369101e;
        if (!kVar.d(n0Var) || bundle == null || !kotlin.jvm.internal.o.b(extraDataKey, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            u2.n0 n0Var2 = u2.h0.f369037q;
            if (!kVar.d(n0Var2) || bundle == null || !kotlin.jvm.internal.o.b(extraDataKey, "androidx.compose.ui.semantics.testTag") || (str = (String) u2.l.a(kVar, n0Var2)) == null) {
                return;
            }
            info.getExtras().putCharSequence(extraDataKey, str);
            return;
        }
        int i18 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i19 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i19 <= 0 || i18 < 0) {
            return;
        }
        if (i18 >= (strH != null ? strH.length() : Integer.MAX_VALUE)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        di5.l lVar = (di5.l) ((u2.a) kVar.e(n0Var)).f368996b;
        boolean z16 = false;
        if (kotlin.jvm.internal.o.b(lVar != null ? (Boolean) lVar.invoke(arrayList) : null, Boolean.TRUE)) {
            w2.k1 k1Var = (w2.k1) arrayList.get(0);
            ArrayList arrayList2 = new ArrayList();
            int i26 = 0;
            while (i26 < i19) {
                int i27 = i18 + i26;
                if (i27 >= k1Var.f388562a.f388551a.length()) {
                    arrayList2.add(z16);
                    i17 = i19;
                } else {
                    z1.g gVarD = k1Var.b(i27).d(!xVar.f369103g.x() ? z1.e.f441007b : o2.a0.d(xVar.c()));
                    z1.g gVarD2 = xVar.d();
                    if (gVarD.b(gVarD2)) {
                        i17 = i19;
                        gVar = new z1.g(Math.max(gVarD.f441013a, gVarD2.f441013a), Math.max(gVarD.f441014b, gVarD2.f441014b), Math.min(gVarD.f441015c, gVarD2.f441015c), Math.min(gVarD.f441016d, gVarD2.f441016d));
                    } else {
                        i17 = i19;
                        gVar = null;
                    }
                    if (gVar != null) {
                        long jA = z1.f.a(gVar.f441013a, gVar.f441014b);
                        AndroidComposeView androidComposeView = xVar2.f6480e;
                        long j16 = androidComposeView.j(jA);
                        long j17 = androidComposeView.j(z1.f.a(gVar.f441015c, gVar.f441016d));
                        rectF = new RectF(z1.e.c(j16), z1.e.d(j16), z1.e.c(j17), z1.e.d(j17));
                    } else {
                        rectF = null;
                    }
                    arrayList2.add(rectF);
                }
                i26++;
                i19 = i17;
                z16 = false;
            }
            Bundle extras = info.getExtras();
            Object[] array = arrayList2.toArray(new RectF[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            extras.putParcelableArray(extraDataKey, (Parcelable[]) array);
        }
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public AccessibilityNodeInfo createAccessibilityNodeInfo(int i16) {
        q2.c1 c1VarC;
        boolean zBooleanValue;
        w2.d dVar;
        u2.k kVarC;
        androidx.lifecycle.y yVar;
        androidx.lifecycle.o lifecycle;
        x xVar = this.f6196a;
        AndroidComposeView androidComposeView = xVar.f6480e;
        m viewTreeOwners = androidComposeView.getViewTreeOwners();
        if (((viewTreeOwners == null || (yVar = viewTreeOwners.f6312a) == null || (lifecycle = yVar.getLifecycle()) == null) ? null : lifecycle.b()) != androidx.lifecycle.n.DESTROYED) {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
            h4.l lVar = new h4.l(accessibilityNodeInfoObtain);
            z3 z3Var = (z3) xVar.g().get(Integer.valueOf(i16));
            if (z3Var != null) {
                u2.x semanticsNode = z3Var.f6526a;
                if (i16 == -1) {
                    WeakHashMap weakHashMap = g4.o1.f235921a;
                    Object objF = g4.x0.f(androidComposeView);
                    View view = objF instanceof View ? (View) objF : null;
                    lVar.f258880b = -1;
                    accessibilityNodeInfoObtain.setParent(view);
                } else {
                    if (semanticsNode.g() == null) {
                        throw new IllegalStateException("semanticsNode " + i16 + " has null parent");
                    }
                    u2.x xVarG = semanticsNode.g();
                    kotlin.jvm.internal.o.d(xVarG);
                    int i17 = androidComposeView.getSemanticsOwner().a().f369102f;
                    int i18 = xVarG.f369102f;
                    int i19 = i18 != i17 ? i18 : -1;
                    lVar.f258880b = i19;
                    accessibilityNodeInfoObtain.setParent(androidComposeView, i19);
                }
                lVar.f258881c = i16;
                accessibilityNodeInfoObtain.setSource(androidComposeView, i16);
                Rect rect = z3Var.f6527b;
                long j16 = androidComposeView.j(z1.f.a(rect.left, rect.top));
                long j17 = androidComposeView.j(z1.f.a(rect.right, rect.bottom));
                lVar.l(new Rect((int) Math.floor(z1.e.c(j16)), (int) Math.floor(z1.e.d(j16)), (int) Math.ceil(z1.e.c(j17)), (int) Math.ceil(z1.e.d(j17))));
                kotlin.jvm.internal.o.g(semanticsNode, "semanticsNode");
                lVar.n("android.view.View");
                u2.n0 n0Var = u2.h0.f369036p;
                u2.k kVar = semanticsNode.f369101e;
                u2.h hVar = (u2.h) u2.l.a(kVar, n0Var);
                q2.w wVar = semanticsNode.f369103g;
                if (hVar != null && (semanticsNode.f369099c || semanticsNode.h().isEmpty())) {
                    int i26 = hVar.f369020a;
                    if (i26 == 4) {
                        h4.g.c(accessibilityNodeInfoObtain).putCharSequence("AccessibilityNodeInfo.roleDescription", androidComposeView.getContext().getResources().getString(R.string.f49066jo1));
                    } else {
                        String str = i26 == 0 ? TypeModifier.BUTTON_CLASS : i26 == 1 ? "android.widget.CheckBox" : i26 == 2 ? "android.widget.Switch" : i26 == 3 ? "android.widget.RadioButton" : i26 == 5 ? "android.widget.ImageView" : null;
                        if (i26 == 5) {
                            q2.w wVarN = wVar.n();
                            while (true) {
                                if (wVarN == null) {
                                    wVarN = null;
                                    break;
                                }
                                u2.m mVarD = u2.y.d(wVarN);
                                if (Boolean.valueOf((mVarD == null || (kVarC = mVarD.c()) == null || !kVarC.f369069e) ? false : true).booleanValue()) {
                                    break;
                                }
                                wVarN = wVarN.n();
                            }
                            if (wVarN == null || kVar.f369069e) {
                                lVar.n(str);
                            }
                        } else {
                            lVar.n(str);
                        }
                    }
                }
                if (h0.e(semanticsNode)) {
                    lVar.n("android.widget.EditText");
                }
                if (semanticsNode.f().d(u2.h0.f369038r)) {
                    lVar.n(TypeModifier.TEXTVIEW_CLASS);
                }
                String packageName = androidComposeView.getContext().getPackageName();
                AccessibilityNodeInfo accessibilityNodeInfo = lVar.f258879a;
                accessibilityNodeInfo.setPackageName(packageName);
                List listE = semanticsNode.e(true, false, true);
                int size = listE.size();
                for (int i27 = 0; i27 < size; i27++) {
                    u2.x xVar2 = (u2.x) listE.get(i27);
                    if (xVar.g().containsKey(Integer.valueOf(xVar2.f369102f))) {
                        k3.o oVar = androidComposeView.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(xVar2.f369103g);
                        if (oVar != null) {
                            accessibilityNodeInfo.addChild(oVar);
                        } else {
                            accessibilityNodeInfo.addChild(androidComposeView, xVar2.f369102f);
                        }
                    }
                }
                if (xVar.f6485m == i16) {
                    lVar.i(true);
                    lVar.b(h4.f.f258864i);
                } else {
                    lVar.i(false);
                    lVar.b(h4.f.f258863h);
                }
                b3.g fontFamilyResolver = androidComposeView.getFontFamilyResolver();
                w2.d dVarI = xVar.i(kVar);
                SpannableString spannableString = (SpannableString) xVar.y(dVarI != null ? e3.a.a(dVarI, androidComposeView.getDensity(), fontFamilyResolver) : null, 100000);
                List list = (List) u2.l.a(kVar, u2.h0.f369038r);
                SpannableString spannableString2 = (SpannableString) xVar.y((list == null || (dVar = (w2.d) ph5.n0.X(list)) == null) ? null : e3.a.a(dVar, androidComposeView.getDensity(), fontFamilyResolver), 100000);
                if (spannableString == null) {
                    spannableString = spannableString2;
                }
                lVar.v(spannableString);
                u2.n0 n0Var2 = u2.h0.f369045y;
                if (kVar.d(n0Var2)) {
                    accessibilityNodeInfo.setContentInvalid(true);
                    accessibilityNodeInfo.setError((CharSequence) u2.l.a(kVar, n0Var2));
                }
                lVar.u((CharSequence) u2.l.a(kVar, u2.h0.f369022b));
                v2.a aVar = (v2.a) u2.l.a(kVar, u2.h0.f369043w);
                if (aVar != null) {
                    lVar.m(true);
                    int iOrdinal = aVar.ordinal();
                    if (iOrdinal == 0) {
                        accessibilityNodeInfo.setChecked(true);
                        if ((hVar != null && hVar.f369020a == 2) && lVar.g() == null) {
                            lVar.u(androidComposeView.getContext().getResources().getString(R.string.hec));
                        }
                    } else if (iOrdinal == 1) {
                        accessibilityNodeInfo.setChecked(false);
                        if ((hVar != null && hVar.f369020a == 2) && lVar.g() == null) {
                            lVar.u(androidComposeView.getContext().getResources().getString(R.string.hdn));
                        }
                    } else if (iOrdinal == 2 && lVar.g() == null) {
                        lVar.u(androidComposeView.getContext().getResources().getString(R.string.g1_));
                    }
                }
                Boolean bool = (Boolean) u2.l.a(kVar, u2.h0.f369042v);
                if (bool != null) {
                    boolean zBooleanValue2 = bool.booleanValue();
                    if (hVar != null && hVar.f369020a == 4) {
                        accessibilityNodeInfo.setSelected(zBooleanValue2);
                    } else {
                        lVar.m(true);
                        accessibilityNodeInfo.setChecked(zBooleanValue2);
                        if (lVar.g() == null) {
                            lVar.u(zBooleanValue2 ? androidComposeView.getContext().getResources().getString(R.string.igx) : androidComposeView.getContext().getResources().getString(R.string.h_a));
                        }
                    }
                }
                if (!kVar.f369069e || semanticsNode.h().isEmpty()) {
                    List list2 = (List) u2.l.a(kVar, u2.h0.f369021a);
                    lVar.p(list2 != null ? (String) ph5.n0.X(list2) : null);
                }
                if (kVar.f369069e) {
                    lVar.s(true);
                }
                String str2 = (String) u2.l.a(kVar, u2.h0.f369037q);
                if (str2 != null) {
                    u2.x xVarG2 = semanticsNode;
                    while (true) {
                        if (xVarG2 == null) {
                            zBooleanValue = false;
                            break;
                        }
                        u2.n0 n0Var3 = u2.j0.f369067a;
                        u2.k kVar2 = xVarG2.f369101e;
                        if (kVar2.d(n0Var3)) {
                            zBooleanValue = ((Boolean) kVar2.e(n0Var3)).booleanValue();
                            break;
                        }
                        xVarG2 = xVarG2.g();
                    }
                    if (zBooleanValue) {
                        accessibilityNodeInfoObtain.setViewIdResourceName(str2);
                    }
                }
                if (((oh5.f0) u2.l.a(kVar, u2.h0.f369028h)) != null) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        accessibilityNodeInfo.setHeading(true);
                    } else {
                        lVar.j(2, true);
                    }
                }
                accessibilityNodeInfoObtain.setPassword(semanticsNode.f().d(u2.h0.f369044x));
                accessibilityNodeInfoObtain.setEditable(h0.e(semanticsNode));
                lVar.q(h0.a(semanticsNode));
                u2.n0 n0Var4 = u2.h0.f369031k;
                lVar.r(kVar.d(n0Var4));
                if (accessibilityNodeInfo.isFocusable()) {
                    accessibilityNodeInfo.setFocused(((Boolean) kVar.e(n0Var4)).booleanValue());
                    if (accessibilityNodeInfo.isFocused()) {
                        lVar.a(2);
                    } else {
                        lVar.a(1);
                    }
                }
                if (semanticsNode.f369099c) {
                    u2.x xVarG3 = semanticsNode.g();
                    c1VarC = xVarG3 != null ? xVarG3.c() : null;
                } else {
                    c1VarC = semanticsNode.c();
                }
                accessibilityNodeInfo.setVisibleToUser(!(c1VarC != null ? c1VarC.n0() : false) && u2.l.a(kVar, u2.h0.f369032l) == null);
                s.e.a(u2.l.a(kVar, u2.h0.f369030j));
                accessibilityNodeInfo.setClickable(false);
                u2.a aVar2 = (u2.a) u2.l.a(kVar, u2.j.f369052b);
                if (aVar2 != null) {
                    boolean zB = kotlin.jvm.internal.o.b(u2.l.a(kVar, u2.h0.f369042v), Boolean.TRUE);
                    accessibilityNodeInfo.setClickable(!zB);
                    if (h0.a(semanticsNode) && !zB) {
                        lVar.b(new h4.f(16, aVar2.f368995a));
                    }
                }
                accessibilityNodeInfo.setLongClickable(false);
                u2.a aVar3 = (u2.a) u2.l.a(kVar, u2.j.f369053c);
                if (aVar3 != null) {
                    accessibilityNodeInfo.setLongClickable(true);
                    if (h0.a(semanticsNode)) {
                        lVar.b(new h4.f(32, aVar3.f368995a));
                    }
                }
                u2.a aVar4 = (u2.a) u2.l.a(kVar, u2.j.f369059i);
                if (aVar4 != null) {
                    lVar.b(new h4.f(16384, aVar4.f368995a));
                }
                if (h0.a(semanticsNode)) {
                    u2.a aVar5 = (u2.a) u2.l.a(kVar, u2.j.f369058h);
                    if (aVar5 != null) {
                        lVar.b(new h4.f(2097152, aVar5.f368995a));
                    }
                    u2.a aVar6 = (u2.a) u2.l.a(kVar, u2.j.f369060j);
                    if (aVar6 != null) {
                        lVar.b(new h4.f(65536, aVar6.f368995a));
                    }
                    u2.a aVar7 = (u2.a) u2.l.a(kVar, u2.j.f369061k);
                    if (aVar7 != null && accessibilityNodeInfo.isFocused()) {
                        ClipDescription primaryClipDescription = androidComposeView.getClipboardManager().f6292a.getPrimaryClipDescription();
                        if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/plain") : false) {
                            lVar.b(new h4.f(32768, aVar7.f368995a));
                        }
                    }
                }
                String strH = xVar.h(semanticsNode);
                if (!(strH == null || strH.length() == 0)) {
                    accessibilityNodeInfoObtain.setTextSelection(xVar.f(semanticsNode), xVar.e(semanticsNode));
                    u2.a aVar8 = (u2.a) u2.l.a(kVar, u2.j.f369057g);
                    lVar.b(new h4.f(131072, aVar8 != null ? aVar8.f368995a : null));
                    lVar.a(256);
                    lVar.a(512);
                    accessibilityNodeInfo.setMovementGranularities(11);
                    List list3 = (List) u2.l.a(kVar, u2.h0.f369021a);
                    if ((list3 == null || list3.isEmpty()) && kVar.d(u2.j.f369051a) && !h0.b(semanticsNode)) {
                        accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfo.getMovementGranularities() | 4 | 16);
                    }
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    ArrayList arrayList = new ArrayList();
                    CharSequence charSequenceH = lVar.h();
                    if (!(charSequenceH == null || charSequenceH.length() == 0) && kVar.d(u2.j.f369051a)) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (kVar.d(u2.h0.f369037q)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (!arrayList.isEmpty()) {
                        j.f6278a.a(accessibilityNodeInfoObtain, arrayList);
                    }
                }
                u2.g gVar = (u2.g) u2.l.a(kVar, u2.h0.f369023c);
                if (gVar != null) {
                    u2.n0 n0Var5 = u2.j.f369056f;
                    if (kVar.d(n0Var5)) {
                        lVar.n("android.widget.SeekBar");
                    } else {
                        lVar.n("android.widget.ProgressBar");
                    }
                    u2.g gVar2 = u2.g.f369015d;
                    float f16 = gVar.f369016a;
                    ji5.f fVar = gVar.f369017b;
                    if (gVar != gVar2) {
                        accessibilityNodeInfoObtain.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) fVar.h()).floatValue(), ((Number) fVar.g()).floatValue(), f16));
                        if (lVar.g() == null) {
                            float fE = ji5.p.e(((((Number) fVar.g()).floatValue() - ((Number) fVar.h()).floatValue()) > 0.0f ? 1 : ((((Number) fVar.g()).floatValue() - ((Number) fVar.h()).floatValue()) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (f16 - ((Number) fVar.h()).floatValue()) / (((Number) fVar.g()).floatValue() - ((Number) fVar.h()).floatValue()), 0.0f, 1.0f);
                            lVar.u(androidComposeView.getContext().getResources().getString(R.string.ju6, Integer.valueOf(fE == 0.0f ? 0 : (fE > 1.0f ? 1 : (fE == 1.0f ? 0 : -1)) == 0 ? 100 : ji5.p.f(fi5.d.b(fE * 100), 1, 99))));
                        }
                    } else if (lVar.g() == null) {
                        lVar.u(androidComposeView.getContext().getResources().getString(R.string.f48160g15));
                    }
                    if (kVar.d(n0Var5) && h0.a(semanticsNode)) {
                        float fFloatValue = ((Number) fVar.g()).floatValue();
                        float fFloatValue2 = ((Number) fVar.h()).floatValue();
                        if (fFloatValue < fFloatValue2) {
                            fFloatValue = fFloatValue2;
                        }
                        if (f16 < fFloatValue) {
                            lVar.b(h4.f.f258867l);
                        }
                        float fFloatValue3 = ((Number) fVar.h()).floatValue();
                        float fFloatValue4 = ((Number) fVar.g()).floatValue();
                        if (fFloatValue3 > fFloatValue4) {
                            fFloatValue3 = fFloatValue4;
                        }
                        if (f16 > fFloatValue3) {
                            lVar.b(h4.f.f258868m);
                        }
                    }
                }
                z.a(lVar, semanticsNode);
                u2.b bVar = (u2.b) u2.l.a(semanticsNode.f(), u2.h0.f369026f);
                if (bVar != null) {
                    accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(bVar.f368998a, bVar.f368999b, false, 0));
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    if (u2.l.a(semanticsNode.f(), u2.h0.f369025e) != null) {
                        List listH = semanticsNode.h();
                        int size2 = listH.size();
                        for (int i28 = 0; i28 < size2; i28++) {
                            u2.x xVar3 = (u2.x) listH.get(i28);
                            if (xVar3.f().d(u2.h0.f369042v)) {
                                arrayList2.add(xVar3);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        boolean zA = r2.a.a(arrayList2);
                        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(zA ? 1 : arrayList2.size(), zA ? arrayList2.size() : 1, false, 0));
                    }
                }
                r2.a.c(semanticsNode, lVar);
                u2.i iVar = (u2.i) u2.l.a(kVar, u2.h0.f369033m);
                u2.a aVar9 = (u2.a) u2.l.a(kVar, u2.j.f369054d);
                if (iVar != null && aVar9 != null) {
                    if (!r2.a.b(semanticsNode)) {
                        lVar.n("android.widget.HorizontalScrollView");
                    }
                    if (((Number) iVar.f369048b.invoke()).floatValue() > 0.0f) {
                        lVar.t(true);
                    }
                    if (h0.a(semanticsNode)) {
                        boolean zO = x.o(iVar);
                        i3.s sVar = i3.s.Rtl;
                        if (zO) {
                            lVar.b(h4.f.f258867l);
                            lVar.b(!(wVar.f332499x == sVar) ? h4.f.f258872q : h4.f.f258870o);
                        }
                        if (x.n(iVar)) {
                            lVar.b(h4.f.f258868m);
                            lVar.b(!(wVar.f332499x == sVar) ? h4.f.f258870o : h4.f.f258872q);
                        }
                    }
                }
                u2.i iVar2 = (u2.i) u2.l.a(kVar, u2.h0.f369034n);
                if (iVar2 != null && aVar9 != null) {
                    if (!r2.a.b(semanticsNode)) {
                        lVar.n("android.widget.ScrollView");
                    }
                    if (((Number) iVar2.f369048b.invoke()).floatValue() > 0.0f) {
                        lVar.t(true);
                    }
                    if (h0.a(semanticsNode)) {
                        if (x.o(iVar2)) {
                            lVar.b(h4.f.f258867l);
                            lVar.b(h4.f.f258871p);
                        }
                        if (x.n(iVar2)) {
                            lVar.b(h4.f.f258868m);
                            lVar.b(h4.f.f258869n);
                        }
                    }
                }
                CharSequence charSequence = (CharSequence) u2.l.a(kVar, u2.h0.f369024d);
                if (Build.VERSION.SDK_INT >= 28) {
                    accessibilityNodeInfo.setPaneTitle(charSequence);
                } else {
                    h4.g.c(accessibilityNodeInfo).putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                }
                if (h0.a(semanticsNode)) {
                    u2.a aVar10 = (u2.a) u2.l.a(kVar, u2.j.f369062l);
                    if (aVar10 != null) {
                        lVar.b(new h4.f(262144, aVar10.f368995a));
                    }
                    u2.a aVar11 = (u2.a) u2.l.a(kVar, u2.j.f369063m);
                    if (aVar11 != null) {
                        lVar.b(new h4.f(524288, aVar11.f368995a));
                    }
                    u2.a aVar12 = (u2.a) u2.l.a(kVar, u2.j.f369064n);
                    if (aVar12 != null) {
                        lVar.b(new h4.f(1048576, aVar12.f368995a));
                    }
                    u2.n0 n0Var6 = u2.j.f369066p;
                    if (kVar.d(n0Var6)) {
                        List list4 = (List) kVar.e(n0Var6);
                        if (list4.size() >= 32) {
                            throw new IllegalStateException("Can't have more than 32 custom actions for one widget");
                        }
                        t0.o oVar2 = new t0.o();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        t0.o oVar3 = xVar.f6487o;
                        if (oVar3.c(i16)) {
                            Map map = (Map) oVar3.e(i16, null);
                            List listW0 = ph5.z.w0(x.D);
                            ArrayList arrayList3 = new ArrayList();
                            if (list4.size() > 0) {
                                s.e.a(list4.get(0));
                                kotlin.jvm.internal.o.d(map);
                                throw null;
                            }
                            if (arrayList3.size() > 0) {
                                s.e.a(arrayList3.get(0));
                                ((Number) ((ArrayList) listW0).get(0)).intValue();
                                throw null;
                            }
                        } else if (list4.size() > 0) {
                            s.e.a(list4.get(0));
                            throw null;
                        }
                        xVar.f6486n.g(i16, oVar2);
                        oVar3.g(i16, linkedHashMap);
                    }
                }
                return accessibilityNodeInfoObtain;
            }
        }
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:46:0x00b3
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:195)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:62)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:124)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0623  */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v46, types: [java.lang.Comparable] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v69 */
    /* JADX WARN: Type inference failed for: r0v70 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Comparable] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Comparable] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Comparable] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r5v13, types: [androidx.compose.ui.platform.c] */
    /* JADX WARN: Type inference failed for: r5v14, types: [androidx.compose.ui.platform.h] */
    /* JADX WARN: Type inference failed for: r5v15, types: [androidx.compose.ui.platform.b, androidx.compose.ui.platform.e] */
    /* JADX WARN: Type inference failed for: r5v16, types: [androidx.compose.ui.platform.b, androidx.compose.ui.platform.d] */
    /* JADX WARN: Type inference failed for: r5v17, types: [androidx.compose.ui.platform.b, androidx.compose.ui.platform.f] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [androidx.compose.ui.platform.g] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00b2 -> B:46:0x00b3). Please report as a decompilation issue!!! */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean performAction(int r18, int r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 1760
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.b0.performAction(int, int, android.os.Bundle):boolean");
    }
}
