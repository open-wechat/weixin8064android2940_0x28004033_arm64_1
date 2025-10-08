package com.tencent.mm.ui.conversation;

import android.view.View;
import android.widget.AbsListView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class ka implements AbsListView.OnScrollListener {

    /* renamed from: d */
    public final /* synthetic */ na f194914d;

    public ka(na naVar) {
        this.f194914d = naVar;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ConversationListView conversationListView;
        com.tencent.mm.storage.p3 p3Var;
        HashMap mapO;
        Collection collectionValues;
        Object next;
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/PreLoadHelper$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ConvExposeHelper convExposeHelper = ConvExposeHelper.f194352d;
        na naVar = this.f194914d;
        convExposeHelper.c(naVar.f195007a, naVar.f195008b, true, true, false);
        o5 o5Var = naVar.f195009c;
        if (o5Var != null && (conversationListView = o5Var.f195043f) != null) {
            int childCount = conversationListView.getChildCount();
            int i19 = 0;
            while (true) {
                if (i19 >= childCount) {
                    break;
                }
                View childAt = conversationListView.getChildAt(i19);
                View viewFindViewById = childAt != null ? childAt.findViewById(R.id.cj1) : null;
                if (viewFindViewById != null && (viewFindViewById.getTag() instanceof b4)) {
                    Object tag = viewFindViewById.getTag();
                    kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.conversation.ConversationWithCacheAdapter.ViewHolder");
                    b4 b4Var = (b4) tag;
                    if (com.tencent.mm.storage.d3.Q3(b4Var.f194566n)) {
                        r3 r3Var = o5Var.f195041d;
                        if (r3Var == null || (mapO = r3Var.o()) == null || (collectionValues = mapO.values()) == null) {
                            p3Var = null;
                        } else {
                            Iterator it = collectionValues.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                } else {
                                    next = it.next();
                                    if (((com.tencent.mm.storage.p3) next).M1 == 66) {
                                        break;
                                    }
                                }
                            }
                            p3Var = (com.tencent.mm.storage.p3) next;
                        }
                        if (!(p3Var != null)) {
                            if (childAt.getBottom() <= o5Var.f195053s) {
                                o5.h(o5Var, 8, false, 2, null);
                            } else {
                                o5Var.f(0, false);
                            }
                        }
                    }
                    if (b4Var.f194567o) {
                        if (b4Var.f194575w != 0 && childAt.getBottom() >= o5Var.f195053s) {
                            o5Var.f(0, false);
                            break;
                        }
                        o5.h(o5Var, 8, false, 2, null);
                    } else if (childAt.getTop() <= o5Var.f195053s) {
                        o5.h(o5Var, 8, false, 2, null);
                        break;
                    }
                }
                i19++;
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/conversation/PreLoadHelper$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/PreLoadHelper$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        na naVar = this.f194914d;
        if (i16 != 0) {
            naVar.b();
        } else {
            if (naVar.f195007a == null) {
                ie0.a.h(this, "com/tencent/mm/ui/conversation/PreLoadHelper$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
                return;
            }
            na.a(naVar, -1);
        }
        ie0.a.h(this, "com/tencent/mm/ui/conversation/PreLoadHelper$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
