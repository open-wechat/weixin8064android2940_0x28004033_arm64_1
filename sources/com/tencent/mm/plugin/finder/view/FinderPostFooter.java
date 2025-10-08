package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001HB\u001d\b\u0016\u0012\b\u0010Q\u001a\u0004\u0018\u00010P\u0012\b\u0010S\u001a\u0004\u0018\u00010R\u00a2\u0006\u0004\bT\u0010UR\"\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010&\u001a\u00020\u001b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R$\u0010.\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00102\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b/\u0010)\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-R*\u0010;\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010?\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b<\u0010\u001d\u001a\u0004\b=\u0010\u001f\"\u0004\b>\u0010!R\"\u0010G\u001a\u00020@8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010O\u001a\u00020H8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010N\u00a8\u0006V"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderPostFooter;", "Landroid/widget/LinearLayout;", "", "Lcom/tencent/mm/ui/MMActivity;", "d", "Lcom/tencent/mm/ui/MMActivity;", "getActivity", "()Lcom/tencent/mm/ui/MMActivity;", "setActivity", "(Lcom/tencent/mm/ui/MMActivity;)V", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "Lcom/tencent/mm/api/SmileyPanel;", "e", "Lcom/tencent/mm/api/SmileyPanel;", "getSmileyPanel", "()Lcom/tencent/mm/api/SmileyPanel;", "setSmileyPanel", "(Lcom/tencent/mm/api/SmileyPanel;)V", "smileyPanel", "Landroid/widget/ImageView;", "f", "Landroid/widget/ImageView;", "getSmileyBtn", "()Landroid/widget/ImageView;", "setSmileyBtn", "(Landroid/widget/ImageView;)V", "smileyBtn", "Landroid/view/View;", "g", "Landroid/view/View;", "getTopicBtn", "()Landroid/view/View;", "setTopicBtn", "(Landroid/view/View;)V", "topicBtn", "h", "getAtBtn", "setAtBtn", "atBtn", "Lcom/tencent/mm/ui/widget/MMEditText;", "i", "Lcom/tencent/mm/ui/widget/MMEditText;", "getEditText", "()Lcom/tencent/mm/ui/widget/MMEditText;", "setEditText", "(Lcom/tencent/mm/ui/widget/MMEditText;)V", "editText", "m", "getShortTitleEt", "setShortTitleEt", "shortTitleEt", "Lkotlin/Function0;", "Loh5/f0;", "o", "Ldi5/a;", "getBackClickListener", "()Ldi5/a;", "setBackClickListener", "(Ldi5/a;)V", "backClickListener", "p", "getContainer", "setContainer", "container", "", "q", "I", "getAtReqCode", "()I", "setAtReqCode", "(I)V", "atReqCode", "Lcom/tencent/mm/plugin/finder/view/hf;", "r", "Lcom/tencent/mm/plugin/finder/view/hf;", "getITopicCallback", "()Lcom/tencent/mm/plugin/finder/view/hf;", "setITopicCallback", "(Lcom/tencent/mm/plugin/finder/view/hf;)V", "iTopicCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-publish_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderPostFooter extends LinearLayout implements r75.a0 {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f123546s = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public MMActivity activity;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public SmileyPanel smileyPanel;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public ImageView smileyBtn;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public View topicBtn;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public View atBtn;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public MMEditText editText;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public MMEditText shortTitleEt;

    /* renamed from: n, reason: collision with root package name */
    public float f123554n;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public di5.a backClickListener;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public View container;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public int atReqCode;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public hf iTopicCallback;

    public FinderPostFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f123554n = com.tencent.mm.sdk.platformtools.d2.a(getContext());
    }

    public final void a(boolean z16, boolean z17) {
        if (z16) {
            getSmileyPanel().setVisibility(0);
            getSmileyBtn().setImageResource(R.drawable.f38039o1);
            getSmileyBtn().setTag(Boolean.TRUE);
            getSmileyPanel().setAlpha(0.0f);
            getSmileyPanel().animate().alpha(1.0f).setDuration(220L).setListener(null).start();
            Context context = getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) context).hideVKB();
        } else {
            getSmileyBtn().setImageResource(R.drawable.f38039o1);
            getSmileyBtn().setTag(Boolean.FALSE);
            getSmileyPanel().animate().alpha(0.0f).setDuration(220L).setListener(new of(this)).start();
            if (z17) {
                Context context2 = getContext();
                kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                ((MMActivity) context2).showVKB();
            }
        }
        if (z16) {
            getSmileyBtn().setImageResource(R.drawable.f38040o2);
        } else {
            getSmileyBtn().setImageResource(R.drawable.f38039o1);
        }
    }

    public final void b(boolean z16) {
        if (a20.f118939a.e() && z16) {
            View atBtn = getAtBtn();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(atBtn, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderPostFooter", "showAtBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            atBtn.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(atBtn, "com/tencent/mm/plugin/finder/view/FinderPostFooter", "showAtBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View atBtn2 = getAtBtn();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(atBtn2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderPostFooter", "showAtBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        atBtn2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(atBtn2, "com/tencent/mm/plugin/finder/view/FinderPostFooter", "showAtBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void c(boolean z16) {
        if (a20.f118939a.b1() && z16) {
            View topicBtn = getTopicBtn();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(topicBtn, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderPostFooter", "showTopicBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            topicBtn.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(topicBtn, "com/tencent/mm/plugin/finder/view/FinderPostFooter", "showTopicBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View topicBtn2 = getTopicBtn();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(topicBtn2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderPostFooter", "showTopicBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        topicBtn2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(topicBtn2, "com/tencent/mm/plugin/finder/view/FinderPostFooter", "showTopicBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final MMActivity getActivity() {
        MMActivity mMActivity = this.activity;
        if (mMActivity != null) {
            return mMActivity;
        }
        kotlin.jvm.internal.o.o(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        throw null;
    }

    public final View getAtBtn() {
        View view = this.atBtn;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("atBtn");
        throw null;
    }

    public final int getAtReqCode() {
        return this.atReqCode;
    }

    public final di5.a getBackClickListener() {
        return this.backClickListener;
    }

    public final View getContainer() {
        return this.container;
    }

    public final MMEditText getEditText() {
        return this.editText;
    }

    public final hf getITopicCallback() {
        hf hfVar = this.iTopicCallback;
        if (hfVar != null) {
            return hfVar;
        }
        kotlin.jvm.internal.o.o("iTopicCallback");
        throw null;
    }

    public final MMEditText getShortTitleEt() {
        return this.shortTitleEt;
    }

    public final ImageView getSmileyBtn() {
        ImageView imageView = this.smileyBtn;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("smileyBtn");
        throw null;
    }

    public final SmileyPanel getSmileyPanel() {
        SmileyPanel smileyPanel = this.smileyPanel;
        if (smileyPanel != null) {
            return smileyPanel;
        }
        kotlin.jvm.internal.o.o("smileyPanel");
        throw null;
    }

    public final View getTopicBtn() {
        View view = this.topicBtn;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("topicBtn");
        throw null;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.n0r);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        setSmileyBtn((ImageView) viewFindViewById);
        getSmileyBtn().setTag(Boolean.FALSE);
        setSmileyPanel(vj.y9.c(getContext(), false));
        getSmileyPanel().setEntranceScene(0);
        getSmileyPanel().setSearchSource(4);
        getSmileyPanel().setBackgroundResource(R.drawable.c3w);
        getSmileyPanel().c();
        getSmileyPanel().d(true);
        getSmileyPanel().e(false, false);
        getSmileyPanel().setVisibility(4);
        getSmileyPanel().i();
        getSmileyPanel().setOnTextOperationListener(new lf(this));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) this.f123554n);
        getSmileyPanel().setLayoutParams(layoutParams);
        addView(getSmileyPanel(), layoutParams);
        getSmileyBtn().setOnClickListener(new mf(this));
        MMEditText mMEditText = this.editText;
        if (mMEditText != null) {
            mMEditText.setBackListener(new nf(this));
        }
    }

    public final void setActivity(MMActivity mMActivity) {
        kotlin.jvm.internal.o.g(mMActivity, "<set-?>");
        this.activity = mMActivity;
    }

    public final void setAtBtn(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.atBtn = view;
    }

    public final void setAtReqCode(int i16) {
        this.atReqCode = i16;
    }

    public final void setBackClickListener(di5.a aVar) {
        this.backClickListener = aVar;
    }

    public final void setContainer(View view) {
        this.container = view;
    }

    public final void setEditText(MMEditText mMEditText) {
        this.editText = mMEditText;
    }

    public final void setITopicCallback(hf hfVar) {
        kotlin.jvm.internal.o.g(hfVar, "<set-?>");
        this.iTopicCallback = hfVar;
    }

    public final void setShortTitleEt(MMEditText mMEditText) {
        this.shortTitleEt = mMEditText;
    }

    public final void setSmileyBtn(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.smileyBtn = imageView;
    }

    public final void setSmileyPanel(SmileyPanel smileyPanel) {
        kotlin.jvm.internal.o.g(smileyPanel, "<set-?>");
        this.smileyPanel = smileyPanel;
    }

    public final void setTopicBtn(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.topicBtn = view;
    }
}
