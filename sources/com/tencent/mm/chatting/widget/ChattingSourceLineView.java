package com.tencent.mm.chatting.widget;

import ah0.v;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import di5.l;
import hl.s;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ku0.b;
import wk5.n0;
import yw0.p;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/chatting/widget/ChattingSourceLineView;", "Lcom/tencent/mm/mvvm/MvvmView;", "Lku0/b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "feature-chatting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ChattingSourceLineView extends MvvmView<b> {

    /* renamed from: f, reason: collision with root package name */
    public s f61669f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChattingSourceLineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public View a(Context context) {
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e0c, (ViewGroup) this, false);
        this.f61669f = new s(viewInflate);
        return viewInflate;
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public void c(p pVar, p pVar2) {
        b bVar = (b) pVar2;
        if (bVar == null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(this, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            a.d(this, arrayList2.toArray(), "com/tencent/mm/chatting/widget/ChattingSourceLineView", "onUpdateViewModel", "(Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(this, "com/tencent/mm/chatting/widget/ChattingSourceLineView", "onUpdateViewModel", "(Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            a.f(this, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (bVar.f294051e != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            a.d(this, arrayList3.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue2 = ((Integer) arrayList3.get(0)).intValue();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Integer.valueOf(iIntValue2));
            Collections.reverse(arrayList4);
            a.d(this, arrayList4.toArray(), "com/tencent/mm/chatting/widget/ChattingSourceLineView", "onUpdateViewModel", "(Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            setVisibility(((Integer) arrayList4.get(0)).intValue());
            a.f(this, "com/tencent/mm/chatting/widget/ChattingSourceLineView", "onUpdateViewModel", "(Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            a.f(this, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            l lVar = bVar.f294051e;
            if (lVar != null) {
                s sVar = this.f61669f;
                if (sVar == null) {
                    o.o("holder");
                    throw null;
                }
                if (sVar.f262916c == null) {
                    sVar.f262916c = (WeImageView) sVar.f262914a.findViewById(R.id.ne8);
                }
                WeImageView weImageView = sVar.f262916c;
                o.f(weImageView, "getSourceIv(...)");
                s sVar2 = this.f61669f;
                if (sVar2 == null) {
                    o.o("holder");
                    throw null;
                }
                if (sVar2.f262915b == null) {
                    sVar2.f262915b = (MMTextView) sVar2.f262914a.findViewById(R.id.nec);
                }
                MMTextView mMTextView = sVar2.f262915b;
                o.f(mMTextView, "getSourceTv(...)");
                lVar.invoke(new ku0.c(this, weImageView, mMTextView));
                return;
            }
            return;
        }
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal3 = c.f279565a;
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        a.d(this, arrayList5.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue3 = ((Integer) arrayList5.get(0)).intValue();
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(Integer.valueOf(iIntValue3));
        Collections.reverse(arrayList6);
        a.d(this, arrayList6.toArray(), "com/tencent/mm/chatting/widget/ChattingSourceLineView", "onUpdateViewModel", "(Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        setVisibility(((Integer) arrayList6.get(0)).intValue());
        a.f(this, "com/tencent/mm/chatting/widget/ChattingSourceLineView", "onUpdateViewModel", "(Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        a.f(this, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (n0.K(bVar.f294050d)) {
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            a.d(this, arrayList7.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue4 = ((Integer) arrayList7.get(0)).intValue();
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(Integer.valueOf(iIntValue4));
            Collections.reverse(arrayList8);
            a.d(this, arrayList8.toArray(), "com/tencent/mm/chatting/widget/ChattingSourceLineView", "onUpdateViewModel", "(Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            setVisibility(((Integer) arrayList8.get(0)).intValue());
            a.f(this, "com/tencent/mm/chatting/widget/ChattingSourceLineView", "onUpdateViewModel", "(Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            a.f(this, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        s sVar3 = this.f61669f;
        if (sVar3 == null) {
            o.o("holder");
            throw null;
        }
        if (sVar3.f262916c == null) {
            sVar3.f262916c = (WeImageView) sVar3.f262914a.findViewById(R.id.ne8);
        }
        WeImageView weImageView2 = sVar3.f262916c;
        Boolean bool = Boolean.FALSE;
        ArrayList arrayList9 = new ArrayList();
        arrayList9.add(0);
        Collections.reverse(arrayList9);
        a.d(weImageView2, arrayList9.toArray(), "com/tencent/mm/kt/CommonKt", "visibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue5 = ((Integer) arrayList9.get(0)).intValue();
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(Integer.valueOf(iIntValue5));
        Collections.reverse(arrayList10);
        a.d(weImageView2, arrayList10.toArray(), "com/tencent/mm/chatting/widget/ChattingSourceLineView", "onUpdateViewModel", "(Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        weImageView2.setVisibility(((Integer) arrayList10.get(0)).intValue());
        a.f(weImageView2, "com/tencent/mm/chatting/widget/ChattingSourceLineView", "onUpdateViewModel", "(Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        a.f(weImageView2, "com/tencent/mm/kt/CommonKt", "visibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (((View) v.D(bool, weImageView2)) == null) {
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(8);
            Collections.reverse(arrayList11);
            a.d(weImageView2, arrayList11.toArray(), "com/tencent/mm/kt/CommonKt", "visibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue6 = ((Integer) arrayList11.get(0)).intValue();
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(Integer.valueOf(iIntValue6));
            Collections.reverse(arrayList12);
            a.d(weImageView2, arrayList12.toArray(), "com/tencent/mm/chatting/widget/ChattingSourceLineView", "onUpdateViewModel", "(Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView2.setVisibility(((Integer) arrayList12.get(0)).intValue());
            a.f(weImageView2, "com/tencent/mm/chatting/widget/ChattingSourceLineView", "onUpdateViewModel", "(Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;Lcom/tencent/mm/modelchatting/basiswidget/SourceLineViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            a.f(weImageView2, "com/tencent/mm/kt/CommonKt", "visibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        s sVar4 = this.f61669f;
        if (sVar4 == null) {
            o.o("holder");
            throw null;
        }
        if (sVar4.f262915b == null) {
            sVar4.f262915b = (MMTextView) sVar4.f262914a.findViewById(R.id.nec);
        }
        sVar4.f262915b.setText(bVar.f294050d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingSourceLineView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
