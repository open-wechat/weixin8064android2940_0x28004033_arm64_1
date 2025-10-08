package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.util.LruCache;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import wq4.k04;

/* loaded from: classes2.dex */
public final class y7 extends UIComponent implements com.tencent.mm.plugin.finder.feed.h7 {

    /* renamed from: d */
    public boolean f128370d;

    /* renamed from: e */
    public final oh5.g f128371e;

    /* renamed from: f */
    public final oh5.g f128372f;

    /* renamed from: g */
    public final oh5.g f128373g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f128371e = oh5.h.a(new v7(this, activity));
        this.f128372f = oh5.h.a(x7.f128264d);
        this.f128373g = oh5.h.a(u7.f127984d);
    }

    public final com.tencent.mm.plugin.finder.view.s4 B3() {
        if (this.f128370d) {
            return C3();
        }
        return null;
    }

    public final com.tencent.mm.plugin.finder.view.s4 C3() {
        return (com.tencent.mm.plugin.finder.view.s4) ((oh5.n) this.f128371e).getValue();
    }

    public final void D3(sf2.w0 msg) {
        FinderCommentDrawer finderCommentDrawer;
        com.tencent.mm.plugin.finder.feed.b7 presenter;
        tn2.n nVar;
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        com.tencent.mm.plugin.finder.view.s4 s4VarB3 = B3();
        if (s4VarB3 == null || (finderCommentDrawer = s4VarB3.f124980a) == null || (presenter = finderCommentDrawer.getPresenter()) == null) {
            return;
        }
        kotlin.jvm.internal.o.g(msg, "msg");
        long jY = ah0.v.Y(msg.f355638c);
        com.tencent.mm.plugin.finder.feed.model.y yVar = presenter.f100476g;
        int iE = yVar.e(jY);
        if (iE == -1) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "onCommentTranslated " + jY, null);
        sf2.y0 y0VarF = yVar.f(iE);
        String str = msg.f355641f;
        if (str == null || str.length() == 0) {
            y0VarF.f355665m = 3;
        } else {
            y0VarF.f355665m = 2;
        }
        y0VarF.f355667o = msg.f355643h;
        y0VarF.f355668p = msg;
        SpannableString spannableString = y0VarF.f355669q;
        if (spannableString == null || spannableString.length() == 0) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str2 = msg.f355641f;
            if (str2 == null) {
                str2 = "";
            }
            ((w90.e) xVar).getClass();
            y0VarF.f355669q = com.tencent.mm.pluginsdk.ui.span.a0.n(presenter.f100473d, str2, 0.0f);
        }
        if ((msg.f355640e && !presenter.S) || y0VarF.f355666n == 0 || (nVar = presenter.f100482o) == null || (recyclerView = nVar.s().getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyItemChanged(iE);
    }

    public final void E3(List itemList) {
        HashMap map;
        kotlin.jvm.internal.o.g(itemList, "itemList");
        if (itemList.isEmpty()) {
            return;
        }
        String strC = com.tencent.mm.sdk.platformtools.k2.c(com.tencent.mm.sdk.platformtools.a3.f181960a);
        kotlin.jvm.internal.o.f(strC, "getActualTranslateLanguageIso(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = itemList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            sf2.y0 y0Var = (sf2.y0) it.next();
            String strI = y0Var.i();
            String strT = ah0.v.t(y0Var.f355659d.y0());
            sf2.w0 w0Var = y0Var.f355668p;
            if (w0Var == null) {
                w0Var = (sf2.w0) ((LruCache) ((oh5.n) this.f128372f).getValue()).get(strT);
            }
            sf2.w0 w0Var2 = null;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentDrawerUIC", "translateComments hit cache ".concat(strT), null);
            if (w0Var == null || !kotlin.jvm.internal.o.b(w0Var.f355637b, strC)) {
                if (strI == null || strI.length() == 0) {
                    y0Var.f355665m = 2;
                } else {
                    w0Var2 = new sf2.w0(strI, strC, strT, null, null, true);
                }
            } else {
                w0Var.f355640e = true;
                D3(w0Var);
            }
            if (w0Var2 != null) {
                arrayList.add(w0Var2);
            }
        }
        com.tencent.mm.plugin.finder.feed.i7 i7Var = (com.tencent.mm.plugin.finder.feed.i7) ((oh5.n) this.f128373g).getValue();
        i7Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            map = i7Var.f101126d;
            if (!zHasNext) {
                break;
            }
            Object next = it5.next();
            sf2.w0 w0Var3 = (sf2.w0) next;
            boolean zContainsKey = map.containsKey(w0Var3.f355638c);
            if (zContainsKey) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderCommentTranslation", "doTranslate msgId %s is inQueue", w0Var3.f355638c);
            }
            if (!zContainsKey) {
                arrayList2.add(next);
            }
        }
        i7Var.f101125c.addAll(0, arrayList2);
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            sf2.w0 w0Var4 = (sf2.w0) it6.next();
            map.put(w0Var4.f355638c, Integer.valueOf(w0Var4.f355644i));
        }
        i7Var.a();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        FinderCommentFooter footer;
        FinderCommentFooter footer2;
        CommentDrawerContract.CloseDrawerCallback closeDrawerCallback;
        FinderCommentFooter footer3;
        ArrayList<String> stringArrayListExtra;
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.plugin.finder.view.s4 s4VarB3 = B3();
        if (s4VarB3 != null) {
            if (i16 == 502) {
                String str = (intent == null || (stringArrayListExtra = intent.getStringArrayListExtra("key_select_image_list")) == null) ? null : (String) ph5.n0.X(stringArrayListExtra);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentComponent", "image %s", str);
                FinderCommentDrawer finderCommentDrawer = s4VarB3.f124980a;
                if (finderCommentDrawer != null && (footer3 = finderCommentDrawer.getFooter()) != null) {
                    footer3.w(str);
                }
            }
            if (intent == null) {
                return;
            }
            if (((Number) com.tencent.mm.plugin.finder.storage.a20.f118939a.m().p()).intValue() == 1 && i16 == 500) {
                com.tencent.mm.plugin.finder.view.p4 p4Var = (com.tencent.mm.plugin.finder.view.p4) com.tencent.mm.plugin.finder.view.s4.f124979k.remove(Long.valueOf(intent.getLongExtra("COMMENT_RESULT_KEY", 0L)));
                if (p4Var != null && (closeDrawerCallback = s4VarB3.f124984e) != null) {
                    closeDrawerCallback.a(p4Var.f124782a, p4Var.f124783b, false);
                }
            }
            if (i16 == 501) {
                if (i17 != -1) {
                    FinderCommentDrawer finderCommentDrawer2 = s4VarB3.f124980a;
                    if (finderCommentDrawer2 == null || (footer = finderCommentDrawer2.getFooter()) == null) {
                        return;
                    }
                    footer.getEditText().postDelayed(new com.tencent.mm.plugin.finder.view.i5(footer), 300L);
                    return;
                }
                byte[] byteArrayExtra = intent.getByteArrayExtra("key_select_contact");
                if (byteArrayExtra != null) {
                    try {
                        k04 k04Var = new k04();
                        k04Var.parseFrom(byteArrayExtra);
                        FinderCommentDrawer finderCommentDrawer3 = s4VarB3.f124980a;
                        if (finderCommentDrawer3 == null || (footer2 = finderCommentDrawer3.getFooter()) == null) {
                            return;
                        }
                        footer2.t(k04Var);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderCommentComponent", "onActivityResult LocalFinderAtContact parseFrom:%s", e16.getMessage());
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0079  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onBackPressed() {
        /*
            r7 = this;
            com.tencent.mm.plugin.finder.view.s4 r0 = r7.B3()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L10
            boolean r0 = r0.b()
            if (r0 != r1) goto L10
            r0 = r1
            goto L11
        L10:
            r0 = r2
        L11:
            if (r0 == 0) goto L97
            android.app.Activity r0 = r7.getContext()
            java.lang.String r3 = "context"
            kotlin.jvm.internal.o.g(r0, r3)
            d05.z r4 = d05.z.f207384a
            boolean r5 = r0 instanceof androidx.appcompat.app.AppCompatActivity
            java.lang.String r6 = "Check failed."
            if (r5 == 0) goto L8d
            androidx.appcompat.app.AppCompatActivity r0 = (androidx.appcompat.app.AppCompatActivity) r0
            d05.v r0 = r4.a(r0)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.ni> r5 = com.tencent.mm.plugin.finder.viewmodel.component.ni.class
            androidx.lifecycle.c1 r0 = r0.a(r5)
            com.tencent.mm.plugin.finder.viewmodel.component.ni r0 = (com.tencent.mm.plugin.finder.viewmodel.component.ni) r0
            com.tencent.mm.plugin.finder.webview.l0 r0 = r0.f127203d
            if (r0 == 0) goto L4a
            ep2.l r5 = r0.f128683b
            boolean r5 = r5.isAttachedToWindow()
            if (r5 != 0) goto L45
            boolean r0 = r0.f128687f
            if (r0 == 0) goto L43
            goto L45
        L43:
            r0 = r2
            goto L46
        L45:
            r0 = r1
        L46:
            if (r0 != r1) goto L4a
            r0 = r1
            goto L4b
        L4a:
            r0 = r2
        L4b:
            if (r0 != 0) goto L97
            android.app.Activity r0 = r7.getContext()
            kotlin.jvm.internal.o.g(r0, r3)
            boolean r3 = r0 instanceof androidx.appcompat.app.AppCompatActivity
            if (r3 == 0) goto L83
            androidx.appcompat.app.AppCompatActivity r0 = (androidx.appcompat.app.AppCompatActivity) r0
            d05.v r0 = r4.a(r0)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.z7> r3 = com.tencent.mm.plugin.finder.viewmodel.component.z7.class
            d05.b0 r0 = r0.e(r3)
            com.tencent.mm.plugin.finder.viewmodel.component.z7 r0 = (com.tencent.mm.plugin.finder.viewmodel.component.z7) r0
            if (r0 == 0) goto L76
            com.tencent.mm.plugin.finder.view.FinderLikeDrawer r0 = r0.f128464d
            if (r0 == 0) goto L71
            boolean r0 = r0.q()
            goto L72
        L71:
            r0 = r2
        L72:
            if (r0 != r1) goto L76
            r0 = r1
            goto L77
        L76:
            r0 = r2
        L77:
            if (r0 != 0) goto L97
            com.tencent.mm.plugin.finder.view.s4 r0 = r7.B3()
            if (r0 == 0) goto L82
            r0.a()
        L82:
            return r1
        L83:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = r6.toString()
            r0.<init>(r1)
            throw r0
        L8d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = r6.toString()
            r0.<init>(r1)
            throw r0
        L97:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.y7.onBackPressed():boolean");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.V().p()).booleanValue()) {
            return;
        }
        C3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        FinderCommentDrawer finderCommentDrawer;
        com.tencent.mm.plugin.finder.view.s4 s4VarB3 = B3();
        if (s4VarB3 != null && (finderCommentDrawer = s4VarB3.f124980a) != null) {
            finderCommentDrawer.b();
        }
        oh5.g gVar = this.f128373g;
        ArrayList arrayList = ((com.tencent.mm.plugin.finder.feed.i7) ((oh5.n) gVar).getValue()).f101124b;
        if (arrayList.contains(this)) {
            arrayList.remove(this);
        }
        com.tencent.mm.plugin.finder.feed.i7 i7Var = (com.tencent.mm.plugin.finder.feed.i7) ((oh5.n) gVar).getValue();
        com.tencent.mm.plugin.finder.feed.q10 q10Var = i7Var.f101123a;
        if (q10Var != null) {
            if (q10Var.f102923d != null) {
                q10Var.f102924e.d();
                g32.n3 n3Var = q10Var.f102923d;
                if (n3Var != null) {
                    n3Var.e();
                }
            }
            q10Var.f102923d = null;
            q10Var.f102922c = false;
        }
        i7Var.f101126d.clear();
        i7Var.f101125c.clear();
        i7Var.f101124b.clear();
        ((LruCache) ((oh5.n) this.f128372f).getValue()).evictAll();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        B3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        FinderCommentDrawer finderCommentDrawer;
        tn2.n nVar;
        com.tencent.mm.plugin.finder.view.s4 s4VarB3 = B3();
        if (s4VarB3 == null || (finderCommentDrawer = s4VarB3.f124980a) == null) {
            return;
        }
        finderCommentDrawer.x(false);
        com.tencent.mm.plugin.finder.feed.b7 b7Var = finderCommentDrawer.presenter;
        View view = (b7Var == null || (nVar = b7Var.f100482o) == null) ? null : nVar.B;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            View view2 = view;
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderCommentDrawer", "onUIResume", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/FinderCommentDrawer", "onUIResume", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        com.tencent.mm.plugin.finder.feed.b7 b7Var2 = finderCommentDrawer.presenter;
        tn2.n nVar2 = b7Var2 != null ? b7Var2.f100482o : null;
        if (nVar2 != null) {
            nVar2.B = null;
        }
        if (finderCommentDrawer.q()) {
            finderCommentDrawer.w();
        }
    }
}
