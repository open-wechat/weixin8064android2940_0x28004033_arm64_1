package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class AtContactWidget extends LinearLayout {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f156505p = 0;

    /* renamed from: d, reason: collision with root package name */
    public Activity f156506d;

    /* renamed from: e, reason: collision with root package name */
    public View f156507e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f156508f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f156509g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f156510h;

    /* renamed from: i, reason: collision with root package name */
    public PreviewContactView f156511i;

    /* renamed from: m, reason: collision with root package name */
    public SnsUploadConfigView f156512m;

    /* renamed from: n, reason: collision with root package name */
    public List f156513n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f156514o;

    public AtContactWidget(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f156513n = new LinkedList();
        this.f156514o = false;
        d(context);
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("cleanAtList", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        if (this.f156513n == null) {
            this.f156513n = new LinkedList();
        }
        this.f156513n.clear();
        PreviewContactView previewContactView = this.f156511i;
        if (previewContactView != null) {
            previewContactView.setList(this.f156513n);
        }
        f();
        TextView textView = this.f156509g;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.f156510h;
        if (textView2 != null) {
            textView2.setTextColor(getResources().getColor(R.color.a0c));
        }
        SnsMethodCalculate.markEndTimeMs("cleanAtList", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("contentDescription", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        StringBuilder sb6 = new StringBuilder();
        Iterator it = this.f156513n.iterator();
        while (it.hasNext()) {
            sb6.append(nt0.b2.j((String) it.next()).k2() + ",");
        }
        this.f156507e.setContentDescription(((Object) this.f156510h.getText()) + " " + ((Object) sb6));
        SnsMethodCalculate.markEndTimeMs("contentDescription", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
    }

    public final void c() {
        SnsMethodCalculate.markStartTimeMs("goToSelectTogether", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        Intent intent = new Intent();
        intent.setClassName(this.f156506d, "com.tencent.mm.ui.contact.SnsSelectConversationUI");
        intent.putExtra("Select_Conv_ui_title", this.f156506d.getString(R.string.jgi));
        intent.putExtra("Select_Contact", com.tencent.mm.sdk.platformtools.x8.c1(this.f156513n, ","));
        Activity activity = this.f156506d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(6);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/AtContactWidget", "goToSelectTogether", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        SnsMethodCalculate.markEndTimeMs("goToSelectTogether", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
    }

    public void d(Context context) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        this.f156506d = (Activity) context;
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(getLayoutResource(), this);
        this.f156507e = viewInflate;
        this.f156511i = (PreviewContactView) viewInflate.findViewById(R.id.a5i);
        this.f156508f = (WeImageView) this.f156507e.findViewById(R.id.a5j);
        this.f156509g = (TextView) this.f156507e.findViewById(R.id.a5l);
        this.f156510h = (TextView) this.f156507e.findViewById(R.id.a5m);
        if (com.tencent.mm.plugin.sns.model.j4.a()) {
            this.f156510h.setText(R.string.jgi);
            View viewFindViewById = this.f156507e.findViewById(R.id.a5n);
            int i16 = (com.tencent.mm.plugin.sns.model.j4.b() || com.tencent.mm.plugin.sns.model.j4.c()) ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/AtContactWidget", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/AtContactWidget", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById2 = this.f156507e.findViewById(R.id.a5n);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/AtContactWidget", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/sns/ui/AtContactWidget", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f156507e.setOnClickListener(new v0(this));
        this.f156507e.post(new w0(this));
        b();
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.AtContactWidget");
    }

    public boolean e(int i16, int i17, Intent intent, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        String stringExtra = intent.getStringExtra("Select_Contact");
        new LinkedList();
        List<String> linkedList = (stringExtra == null || stringExtra.equals("")) ? new LinkedList() : com.tencent.mm.sdk.platformtools.x8.P1(stringExtra.split(","));
        if (this.f156513n == null) {
            this.f156513n = new LinkedList();
        }
        this.f156513n.clear();
        for (String str : linkedList) {
            if (!this.f156513n.contains(str)) {
                this.f156513n.add(str);
            }
        }
        PreviewContactView previewContactView = this.f156511i;
        if (previewContactView != null) {
            previewContactView.setList(this.f156513n);
        }
        g(z16);
        TextView textView = this.f156510h;
        if (textView != null) {
            textView.setTextColor(getResources().getColor(linkedList.isEmpty() ? R.color.a0c : R.color.f36036su));
        }
        if (this.f156514o) {
            SnsMethodCalculate.markStartTimeMs("dealAtNumTv", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
            this.f156513n.size();
            if (!this.f156514o || this.f156509g == null || this.f156513n.size() <= 0) {
                this.f156509g.setVisibility(8);
            } else {
                this.f156509g.setVisibility(0);
                if (this.f156513n.size() < 100) {
                    this.f156509g.setText(this.f156513n.size() + "");
                    this.f156509g.setBackgroundResource(com.tencent.mm.ui.tools.tb.b(getContext(), this.f156513n.size()));
                } else {
                    this.f156509g.setText("");
                    this.f156509g.setBackgroundResource(R.raw.badge_count_more);
                }
            }
            SnsMethodCalculate.markEndTimeMs("dealAtNumTv", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        }
        f();
        b();
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        return true;
    }

    public final void f() {
        SnsMethodCalculate.markStartTimeMs("updateLayoutWidth", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        if (this.f156513n.size() > 0) {
            this.f156508f.s(getWithDrawableId(), R.color.aaq);
        } else {
            this.f156508f.s(getWithEmptyDrawableId(), R.color.f36094ui);
        }
        SnsMethodCalculate.markEndTimeMs("updateLayoutWidth", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
    }

    public void g(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("updateWithTaInfo", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        if (this.f156513n.size() <= 0 || z16 || !com.tencent.mm.plugin.sns.model.j4.a()) {
            View viewFindViewById = getRootView().findViewById(R.id.mvt);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/AtContactWidget", "updateWithTaInfo", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/AtContactWidget", "updateWithTaInfo", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById2 = getRootView().findViewById(R.id.mvt);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/AtContactWidget", "updateWithTaInfo", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/sns/ui/AtContactWidget", "updateWithTaInfo", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("updateWithTaInfo", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
    }

    public List<String> getAtList() {
        SnsMethodCalculate.markStartTimeMs("getAtList", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        if (this.f156513n == null) {
            this.f156513n = new LinkedList();
        }
        List<String> list = this.f156513n;
        SnsMethodCalculate.markEndTimeMs("getAtList", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        return list;
    }

    public int getLayoutResource() {
        SnsMethodCalculate.markStartTimeMs("getLayoutResource", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        SnsMethodCalculate.markEndTimeMs("getLayoutResource", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        return R.layout.f44249io;
    }

    public int getWithDrawableId() {
        SnsMethodCalculate.markStartTimeMs("getWithDrawableId", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        if (com.tencent.mm.plugin.sns.model.j4.a()) {
            SnsMethodCalculate.markEndTimeMs("getWithDrawableId", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
            return R.raw.icon_filled_together;
        }
        SnsMethodCalculate.markEndTimeMs("getWithDrawableId", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        return R.raw.album_mention_icon_pressed;
    }

    public int getWithEmptyDrawableId() {
        SnsMethodCalculate.markStartTimeMs("getWithEmptyDrawableId", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        if (com.tencent.mm.plugin.sns.model.j4.a()) {
            SnsMethodCalculate.markEndTimeMs("getWithEmptyDrawableId", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
            return R.raw.icon_outlined_together;
        }
        SnsMethodCalculate.markEndTimeMs("getWithEmptyDrawableId", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        return R.raw.album_mention_icon_normal;
    }

    public void setShowAtList(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setShowAtList", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        PreviewContactView previewContactView = this.f156511i;
        if (previewContactView != null) {
            previewContactView.setVisibility(z16 ? 0 : 8);
        }
        SnsMethodCalculate.markEndTimeMs("setShowAtList", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
    }

    public void setShowAtNum(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setShowAtNum", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        this.f156514o = z16;
        SnsMethodCalculate.markEndTimeMs("setShowAtNum", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
    }

    public void setShowAtTips(boolean z16) {
        TextView textView;
        SnsMethodCalculate.markStartTimeMs("setShowAtTips", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        if (this.f156507e != null && (textView = this.f156510h) != null) {
            textView.setVisibility(z16 ? 0 : 8);
        }
        SnsMethodCalculate.markEndTimeMs("setShowAtTips", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
    }

    public AtContactWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f156513n = new LinkedList();
        this.f156514o = false;
        d(context);
    }
}
