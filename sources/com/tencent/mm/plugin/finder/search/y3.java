package com.tencent.mm.plugin.finder.search;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.vl2;

/* loaded from: classes2.dex */
public final class y3 extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ a4 f118545d;

    public y3(a4 a4Var) {
        this.f118545d = a4Var;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f118545d.f118187i;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        List list = this.f118545d.f118187i;
        kotlin.jvm.internal.o.d(list);
        return list.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        v3 v3Var;
        View viewInflate;
        int i17;
        int lineEnd;
        int lineEnd2;
        int i18;
        a4 a4Var = this.f118545d;
        if (view == null) {
            kotlin.jvm.internal.o.d(viewGroup);
            viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.b5e, viewGroup, false);
            v3Var = new v3(a4Var);
            View viewFindViewById = viewInflate.findViewById(R.id.eho);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            v3Var.f118510a = (TextView) viewFindViewById;
            View viewFindViewById2 = viewInflate.findViewById(R.id.ehn);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            v3Var.f118511b = (TextView) viewFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(R.id.h0_);
            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
            v3Var.f118512c = (TextView) viewFindViewById3;
            View viewFindViewById4 = viewInflate.findViewById(R.id.d1y);
            kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
            v3Var.f118513d = viewFindViewById4;
            View viewFindViewById5 = viewInflate.findViewById(R.id.eif);
            kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
            v3Var.f118514e = viewFindViewById5;
            viewInflate.setTag(v3Var);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.search.FinderPopularListLogic.HotWordItemHolder");
            v3Var = (v3) tag;
            viewInflate = view;
        }
        List list = a4Var.f118187i;
        kotlin.jvm.internal.o.d(list);
        String string = ((vl2) list.get(i16)).getString(0);
        if (string == null) {
            string = "";
        }
        List list2 = a4Var.f118187i;
        kotlin.jvm.internal.o.d(list2);
        String string2 = ((vl2) list2.get(i16)).getString(5);
        if (x8.K0(string2)) {
            v3Var.b().setVisibility(0);
            v3Var.b().setText(string);
            TextView textView = v3Var.f118511b;
            if (textView == null) {
                kotlin.jvm.internal.o.o("lastLineText");
                throw null;
            }
            textView.setVisibility(8);
            v3Var.a().setVisibility(8);
            i17 = 4;
        } else {
            int i19 = a4Var.f118179a;
            StaticLayout staticLayout = new StaticLayout(string, 0, string.length(), v3Var.b().getPaint(), i19, Layout.Alignment.ALIGN_NORMAL, 1.0f, 1.0f, true);
            if (staticLayout.getLineCount() > 0) {
                int lineCount = staticLayout.getLineCount();
                staticLayout.getLineEnd(0);
                if (lineCount > 1) {
                    lineEnd2 = staticLayout.getLineEnd(staticLayout.getLineCount() - 2);
                    lineEnd = staticLayout.getLineEnd(staticLayout.getLineCount() - 1);
                } else {
                    lineEnd = staticLayout.getLineEnd(staticLayout.getLineCount() - 1);
                    lineEnd2 = 0;
                }
                String strSubstring = string.substring(lineEnd2, lineEnd);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopularListLogic", "lastLineText :".concat(strSubstring), null);
                TextView textView2 = v3Var.f118511b;
                if (textView2 == null) {
                    kotlin.jvm.internal.o.o("lastLineText");
                    throw null;
                }
                TextPaint paint = textView2.getPaint();
                float fMeasureText = paint != null ? paint.measureText(strSubstring, 0, strSubstring.length()) : 0.0f;
                TextPaint paint2 = v3Var.a().getPaint();
                float fMeasureText2 = paint2 != null ? paint2.measureText(string2) : 0.0f;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopularListLogic", "\u63a8\u8350\u539f\u56e0\u4e0d\u5728\u540c\u4e00\u884c", null);
                v3Var.a().setVisibility(0);
                if (fMeasureText + fMeasureText2 + a4Var.f118180b > i19) {
                    v3Var.b().setVisibility(0);
                    v3Var.b().setText(string);
                    TextView textView3 = v3Var.f118511b;
                    if (textView3 == null) {
                        kotlin.jvm.internal.o.o("lastLineText");
                        throw null;
                    }
                    textView3.setText("");
                    i17 = 4;
                    textView3.setVisibility(4);
                    View view2 = v3Var.f118514e;
                    if (view2 == null) {
                        kotlin.jvm.internal.o.o("lastLineDivider");
                        throw null;
                    }
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderPopularListLogic$PopularListAdapter", "setHotWord", "(Lcom/tencent/mm/plugin/finder/search/FinderPopularListLogic$HotWordItemHolder;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/FinderPopularListLogic$PopularListAdapter", "setHotWord", "(Lcom/tencent/mm/plugin/finder/search/FinderPopularListLogic$HotWordItemHolder;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    v3Var.a().setText(string2);
                } else {
                    i17 = 4;
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopularListLogic", "\u63a8\u8350\u539f\u56e0\u5728\u540c\u4e00\u884c", null);
                    if (lineCount == 1) {
                        v3Var.b().setVisibility(8);
                        i18 = 0;
                    } else {
                        i18 = 0;
                        v3Var.b().setVisibility(0);
                        TextView textViewB = v3Var.b();
                        String strSubstring2 = string.substring(0, lineEnd2);
                        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                        textViewB.setText(strSubstring2);
                    }
                    TextView textView4 = v3Var.f118511b;
                    if (textView4 == null) {
                        kotlin.jvm.internal.o.o("lastLineText");
                        throw null;
                    }
                    textView4.setVisibility(i18);
                    textView4.setText(strSubstring);
                    View view3 = v3Var.f118514e;
                    if (view3 == null) {
                        kotlin.jvm.internal.o.o("lastLineDivider");
                        throw null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderPopularListLogic$PopularListAdapter", "setHotWord", "(Lcom/tencent/mm/plugin/finder/search/FinderPopularListLogic$HotWordItemHolder;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/finder/search/FinderPopularListLogic$PopularListAdapter", "setHotWord", "(Lcom/tencent/mm/plugin/finder/search/FinderPopularListLogic$HotWordItemHolder;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    v3Var.a().setText(string2);
                }
            } else {
                i17 = 4;
            }
        }
        if (i16 == getCount() - 1) {
            View view4 = v3Var.f118513d;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("dividerView");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(Integer.valueOf(i17));
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/search/FinderPopularListLogic$PopularListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/search/FinderPopularListLogic$PopularListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view5 = v3Var.f118513d;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("dividerView");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/search/FinderPopularListLogic$PopularListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/search/FinderPopularListLogic$PopularListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int count = getCount();
        MMActivity mMActivity = a4Var.f118182d;
        if (count == 1) {
            if (i16 == 0) {
                viewInflate.setBackground(mMActivity.getResources().getDrawable(R.drawable.auk));
            }
        } else if (getCount() > 1) {
            if (i16 == 0) {
                viewInflate.setBackground(mMActivity.getResources().getDrawable(R.drawable.aum));
            } else if (i16 == getCount() - 1) {
                viewInflate.setBackground(mMActivity.getResources().getDrawable(R.drawable.aul));
            } else {
                viewInflate.setBackgroundColor(mMActivity.getResources().getColor(R.color.aaw));
            }
        }
        return viewInflate;
    }
}
