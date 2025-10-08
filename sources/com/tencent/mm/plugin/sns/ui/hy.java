package com.tencent.mm.plugin.sns.ui;

import android.widget.ListView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class hy {

    /* renamed from: h, reason: collision with root package name */
    public int f158733h;

    /* renamed from: i, reason: collision with root package name */
    public final ListView f158734i;

    /* renamed from: j, reason: collision with root package name */
    public final SnsCommentFooter f158735j;

    /* renamed from: a, reason: collision with root package name */
    public int f158726a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f158727b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f158728c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f158729d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f158730e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f158731f = -1;

    /* renamed from: g, reason: collision with root package name */
    public boolean f158732g = false;

    /* renamed from: k, reason: collision with root package name */
    public final Runnable f158736k = new ey(this);

    /* renamed from: l, reason: collision with root package name */
    public final Runnable f158737l = new fy(this);

    /* renamed from: m, reason: collision with root package name */
    public final Runnable f158738m = new gy(this);

    public hy(ListView listView, SnsCommentFooter snsCommentFooter) {
        this.f158734i = listView;
        this.f158735j = snsCommentFooter;
    }

    public static /* synthetic */ ListView a(hy hyVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
        ListView listView = hyVar.f158734i;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
        return listView;
    }

    public static /* synthetic */ SnsCommentFooter b(hy hyVar) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
        SnsCommentFooter snsCommentFooter = hyVar.f158735j;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
        return snsCommentFooter;
    }

    public static /* synthetic */ int c(hy hyVar) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
        int i16 = hyVar.f158731f;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
        return i16;
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("scrollDown", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
        SnsMethodCalculate.markStartTimeMs("scrollDown", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
        if (this.f158732g) {
            this.f158732g = false;
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(this.f158738m, 30L);
            this.f158733h = 10;
            SnsMethodCalculate.markEndTimeMs("scrollDown", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
        } else {
            SnsMethodCalculate.markEndTimeMs("scrollDown", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
        }
        SnsMethodCalculate.markEndTimeMs("scrollDown", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
    }

    public void e() {
        SnsMethodCalculate.markStartTimeMs("scrollUp2", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
        this.f158732g = true;
        this.f158733h = 20;
        new com.tencent.mm.sdk.platformtools.q3().postDelayed(this.f158737l, 100L);
        SnsMethodCalculate.markEndTimeMs("scrollUp2", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
    }
}
