package com.tencent.mm.plugin.profile.ui.tab.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.tools.l6;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import d05.z;
import di5.a;
import di5.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ng3.p;
import ng3.q;
import ng3.r;
import yf3.q0;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010)\u001a\u00020(\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u00a2\u0006\u0004\b,\u0010-B#\b\u0016\u0012\u0006\u0010)\u001a\u00020(\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u0012\u0006\u0010.\u001a\u00020\u001d\u00a2\u0006\u0004\b,\u0010/J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0006R*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR*\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR*\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR0\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0011\u0010'\u001a\u00020\u001d8F\u00a2\u0006\u0006\u001a\u0004\b%\u0010&\u00a8\u00060"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", MimeTypes.BASE_TYPE_TEXT, "Loh5/f0;", "setVideoTabText", "Landroid/view/ViewGroup;", "getAudioTab", "Lkotlin/Function0;", "F", "Ldi5/a;", "getOnMsgTabSelected", "()Ldi5/a;", "setOnMsgTabSelected", "(Ldi5/a;)V", "onMsgTabSelected", "G", "getOnVideoTabSelected", "setOnVideoTabSelected", "onVideoTabSelected", "H", "getOnAudioTabSelected", "setOnAudioTabSelected", "onAudioTabSelected", "I", "getOnServiceTabSelected", "setOnServiceTabSelected", "onServiceTabSelected", "Lkotlin/Function1;", "", "J", "Ldi5/l;", "getOnTabSelected", "()Ldi5/l;", "setOnTabSelected", "(Ldi5/l;)V", "onTabSelected", "getTabCount", "()I", "tabCount", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class BizProfileTabLayout extends ConstraintLayout {
    public ViewGroup A;
    public ViewGroup B;
    public View C;
    public View D;
    public View E;

    /* renamed from: F, reason: from kotlin metadata */
    public a onMsgTabSelected;

    /* renamed from: G, reason: from kotlin metadata */
    public a onVideoTabSelected;

    /* renamed from: H, reason: from kotlin metadata */
    public a onAudioTabSelected;

    /* renamed from: I, reason: from kotlin metadata */
    public a onServiceTabSelected;

    /* renamed from: J, reason: collision with root package name and from kotlin metadata */
    public l onTabSelected;

    /* renamed from: v, reason: collision with root package name */
    public TextView f145437v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f145438w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f145439x;

    /* renamed from: y, reason: collision with root package name */
    public ViewGroup f145440y;

    /* renamed from: z, reason: collision with root package name */
    public ViewGroup f145441z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BizProfileTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        C();
    }

    public final void A() {
        ViewGroup viewGroup = this.f145440y;
        if (viewGroup == null) {
            o.o("mMsgLayout");
            throw null;
        }
        viewGroup.setVisibility(8);
        ViewGroup viewGroup2 = this.f145441z;
        if (viewGroup2 == null) {
            o.o("mVideoLayout");
            throw null;
        }
        viewGroup2.setVisibility(8);
        ViewGroup viewGroup3 = this.A;
        if (viewGroup3 == null) {
            o.o("mAudioLayout");
            throw null;
        }
        viewGroup3.setVisibility(8);
        ViewGroup viewGroup4 = this.B;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(8);
        } else {
            o.o("mServiceLayout");
            throw null;
        }
    }

    public final void C() {
        ad.b(getContext()).inflate(R.layout.a1p, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.anc);
        o.f(viewFindViewById, "findViewById(...)");
        this.f145437v = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.anl);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f145438w = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.an7);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f145439x = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.anf);
        o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = findViewById(R.id.ane);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f145440y = (ViewGroup) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.ann);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f145441z = (ViewGroup) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.an9);
        o.f(viewFindViewById7, "findViewById(...)");
        this.A = (ViewGroup) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.ani);
        o.f(viewFindViewById8, "findViewById(...)");
        this.B = (ViewGroup) viewFindViewById8;
        ViewGroup viewGroup = this.f145440y;
        if (viewGroup == null) {
            o.o("mMsgLayout");
            throw null;
        }
        l6.a(viewGroup);
        ViewGroup viewGroup2 = this.f145441z;
        if (viewGroup2 == null) {
            o.o("mVideoLayout");
            throw null;
        }
        l6.a(viewGroup2);
        ViewGroup viewGroup3 = this.A;
        if (viewGroup3 == null) {
            o.o("mAudioLayout");
            throw null;
        }
        l6.a(viewGroup3);
        ViewGroup viewGroup4 = this.B;
        if (viewGroup4 == null) {
            o.o("mServiceLayout");
            throw null;
        }
        l6.a(viewGroup4);
        View viewFindViewById9 = findViewById(R.id.and);
        o.f(viewFindViewById9, "findViewById(...)");
        this.C = viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.anm);
        o.f(viewFindViewById10, "findViewById(...)");
        this.D = viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.an8);
        o.f(viewFindViewById11, "findViewById(...)");
        this.E = viewFindViewById11;
        ViewGroup viewGroup5 = this.B;
        if (viewGroup5 == null) {
            o.o("mServiceLayout");
            throw null;
        }
        viewGroup5.setOnClickListener(new ng3.o(this));
        ViewGroup viewGroup6 = this.f145440y;
        if (viewGroup6 == null) {
            o.o("mMsgLayout");
            throw null;
        }
        viewGroup6.setOnClickListener(new p(this));
        ViewGroup viewGroup7 = this.f145440y;
        if (viewGroup7 == null) {
            o.o("mMsgLayout");
            throw null;
        }
        int i16 = viewGroup7.getVisibility() == 0 ? 1 : 0;
        ViewGroup viewGroup8 = this.f145441z;
        if (viewGroup8 == null) {
            o.o("mVideoLayout");
            throw null;
        }
        viewGroup8.setOnClickListener(new q(this, i16));
        int i17 = i16 + 1;
        ViewGroup viewGroup9 = this.A;
        if (viewGroup9 != null) {
            viewGroup9.setOnClickListener(new r(this, i17));
        } else {
            o.o("mAudioLayout");
            throw null;
        }
    }

    public final void E() {
        ViewGroup viewGroup = this.A;
        if (viewGroup == null) {
            o.o("mAudioLayout");
            throw null;
        }
        viewGroup.setVisibility(0);
        View view = this.E;
        if (view == null) {
            o.o("mAudioIndicator");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectAudioTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectAudioTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.C;
        if (view2 == null) {
            o.o("mMsgIndicator");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectAudioTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectAudioTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.D;
        if (view3 == null) {
            o.o("mVideoIndicator");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectAudioTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectAudioTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f145438w;
        if (textView == null) {
            o.o("mVideoTextView");
            throw null;
        }
        textView.setTextColor(getContext().getResources().getColor(R.color.f35704ji));
        TextView textView2 = this.f145437v;
        if (textView2 == null) {
            o.o("mMsgTextView");
            throw null;
        }
        textView2.setTextColor(getContext().getResources().getColor(R.color.f35704ji));
        TextView textView3 = this.f145439x;
        if (textView3 == null) {
            o.o("mAudioTextView");
            throw null;
        }
        textView3.setTextColor(getContext().getResources().getColor(R.color.a0c));
        cl1.p pVar = cl1.p.f24660a;
        TextView textView4 = this.f145437v;
        if (textView4 == null) {
            o.o("mMsgTextView");
            throw null;
        }
        pVar.a(textView4);
        TextView textView5 = this.f145438w;
        if (textView5 == null) {
            o.o("mVideoTextView");
            throw null;
        }
        pVar.a(textView5);
        TextView textView6 = this.f145439x;
        if (textView6 != null) {
            pVar.b(textView6);
        } else {
            o.o("mAudioTextView");
            throw null;
        }
    }

    public final void F() {
        ViewGroup viewGroup = this.f145440y;
        if (viewGroup == null) {
            o.o("mMsgLayout");
            throw null;
        }
        viewGroup.setVisibility(0);
        View view = this.C;
        if (view == null) {
            o.o("mMsgIndicator");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectMsgTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectMsgTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.D;
        if (view2 == null) {
            o.o("mVideoIndicator");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectMsgTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectMsgTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.E;
        if (view3 == null) {
            o.o("mAudioIndicator");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectMsgTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectMsgTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f145437v;
        if (textView == null) {
            o.o("mMsgTextView");
            throw null;
        }
        textView.setTextColor(getContext().getResources().getColor(R.color.a0c));
        TextView textView2 = this.f145438w;
        if (textView2 == null) {
            o.o("mVideoTextView");
            throw null;
        }
        textView2.setTextColor(getContext().getResources().getColor(R.color.f35704ji));
        TextView textView3 = this.f145439x;
        if (textView3 == null) {
            o.o("mAudioTextView");
            throw null;
        }
        textView3.setTextColor(getContext().getResources().getColor(R.color.f35704ji));
        cl1.p pVar = cl1.p.f24660a;
        TextView textView4 = this.f145437v;
        if (textView4 == null) {
            o.o("mMsgTextView");
            throw null;
        }
        pVar.b(textView4);
        TextView textView5 = this.f145438w;
        if (textView5 == null) {
            o.o("mVideoTextView");
            throw null;
        }
        pVar.a(textView5);
        TextView textView6 = this.f145439x;
        if (textView6 == null) {
            o.o("mAudioTextView");
            throw null;
        }
        pVar.a(textView6);
        String string = getResources().getString(R.string.amd);
        o.f(string, "getString(...)");
        Object[] objArr = new Object[1];
        TextView textView7 = this.f145437v;
        if (textView7 == null) {
            o.o("mMsgTextView");
            throw null;
        }
        objArr[0] = textView7.getText();
        String str = String.format(string, Arrays.copyOf(objArr, 1));
        o.f(str, "format(...)");
        Context context = getContext();
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((q0) zVar.a((AppCompatActivity) context).a(q0.class)).setValue("biz_timeline_profile_menu_selected_msg", str);
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        z zVar2 = z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        q0 q0Var = (q0) zVar2.a((AppCompatActivity) context2).a(q0.class);
        TextView textView8 = this.f145438w;
        if (textView8 != null) {
            q0Var.setValue("biz_timeline_profile_menu_selected_video", textView8.getText().toString());
        } else {
            o.o("mVideoTextView");
            throw null;
        }
    }

    public final void G() {
        ViewGroup viewGroup = this.f145441z;
        if (viewGroup == null) {
            o.o("mVideoLayout");
            throw null;
        }
        viewGroup.setVisibility(0);
        View view = this.D;
        if (view == null) {
            o.o("mVideoIndicator");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectVideoTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectVideoTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.C;
        if (view2 == null) {
            o.o("mMsgIndicator");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectVideoTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectVideoTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.E;
        if (view3 == null) {
            o.o("mAudioIndicator");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectVideoTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout", "selectVideoTab", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f145438w;
        if (textView == null) {
            o.o("mVideoTextView");
            throw null;
        }
        textView.setTextColor(getContext().getResources().getColor(R.color.a0c));
        TextView textView2 = this.f145437v;
        if (textView2 == null) {
            o.o("mMsgTextView");
            throw null;
        }
        textView2.setTextColor(getContext().getResources().getColor(R.color.f35704ji));
        TextView textView3 = this.f145439x;
        if (textView3 == null) {
            o.o("mAudioTextView");
            throw null;
        }
        textView3.setTextColor(getContext().getResources().getColor(R.color.f35704ji));
        cl1.p pVar = cl1.p.f24660a;
        TextView textView4 = this.f145437v;
        if (textView4 == null) {
            o.o("mMsgTextView");
            throw null;
        }
        pVar.a(textView4);
        TextView textView5 = this.f145438w;
        if (textView5 == null) {
            o.o("mVideoTextView");
            throw null;
        }
        pVar.b(textView5);
        TextView textView6 = this.f145439x;
        if (textView6 == null) {
            o.o("mAudioTextView");
            throw null;
        }
        pVar.a(textView6);
        String string = getResources().getString(R.string.amd);
        o.f(string, "getString(...)");
        Object[] objArr = new Object[1];
        TextView textView7 = this.f145438w;
        if (textView7 == null) {
            o.o("mVideoTextView");
            throw null;
        }
        objArr[0] = textView7.getText();
        String str = String.format(string, Arrays.copyOf(objArr, 1));
        o.f(str, "format(...)");
        Context context = getContext();
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((q0) zVar.a((AppCompatActivity) context).a(q0.class)).setValue("biz_timeline_profile_menu_selected_video", str);
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        z zVar2 = z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        q0 q0Var = (q0) zVar2.a((AppCompatActivity) context2).a(q0.class);
        TextView textView8 = this.f145437v;
        if (textView8 != null) {
            q0Var.setValue("biz_timeline_profile_menu_selected_msg", textView8.getText().toString());
        } else {
            o.o("mMsgTextView");
            throw null;
        }
    }

    public final ViewGroup getAudioTab() {
        ViewGroup viewGroup = this.A;
        if (viewGroup != null) {
            return viewGroup;
        }
        o.o("mAudioLayout");
        throw null;
    }

    public final a getOnAudioTabSelected() {
        return this.onAudioTabSelected;
    }

    public final a getOnMsgTabSelected() {
        return this.onMsgTabSelected;
    }

    public final a getOnServiceTabSelected() {
        return this.onServiceTabSelected;
    }

    public final l getOnTabSelected() {
        return this.onTabSelected;
    }

    public final a getOnVideoTabSelected() {
        return this.onVideoTabSelected;
    }

    public final int getTabCount() {
        ViewGroup viewGroup = this.f145440y;
        if (viewGroup == null) {
            o.o("mMsgLayout");
            throw null;
        }
        int i16 = viewGroup.getVisibility() == 0 ? 1 : 0;
        ViewGroup viewGroup2 = this.f145441z;
        if (viewGroup2 == null) {
            o.o("mVideoLayout");
            throw null;
        }
        if (viewGroup2.getVisibility() == 0) {
            i16++;
        }
        ViewGroup viewGroup3 = this.A;
        if (viewGroup3 == null) {
            o.o("mAudioLayout");
            throw null;
        }
        if (viewGroup3.getVisibility() == 0) {
            i16++;
        }
        ViewGroup viewGroup4 = this.B;
        if (viewGroup4 != null) {
            return viewGroup4.getVisibility() == 0 ? i16 + 1 : i16;
        }
        o.o("mServiceLayout");
        throw null;
    }

    public final void setOnAudioTabSelected(a aVar) {
        this.onAudioTabSelected = aVar;
    }

    public final void setOnMsgTabSelected(a aVar) {
        this.onMsgTabSelected = aVar;
    }

    public final void setOnServiceTabSelected(a aVar) {
        this.onServiceTabSelected = aVar;
    }

    public final void setOnTabSelected(l lVar) {
        this.onTabSelected = lVar;
    }

    public final void setOnVideoTabSelected(a aVar) {
        this.onVideoTabSelected = aVar;
    }

    public final void setVideoTabText(String text) {
        o.g(text, "text");
        TextView textView = this.f145438w;
        if (textView != null) {
            textView.setText(text);
        } else {
            o.o("mVideoTextView");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BizProfileTabLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        C();
    }
}
