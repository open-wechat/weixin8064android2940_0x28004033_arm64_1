package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;
import wq4.td2;
import wq4.xw0;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u00106\u001a\u000205\u0012\b\u00108\u001a\u0004\u0018\u000107\u00a2\u0006\u0004\b9\u0010:B#\b\u0016\u0012\u0006\u00106\u001a\u000205\u0012\b\u00108\u001a\u0004\u0018\u000107\u0012\u0006\u0010<\u001a\u00020;\u00a2\u0006\u0004\b9\u0010=J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118F@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010(\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00104\u001a\u00020)8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b1\u0010+\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/\u00a8\u0006>"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderExtendActivityView;", "Landroid/widget/FrameLayout;", "", "isEnable", "Loh5/f0;", "setEnable", "Landroid/content/Intent;", "intent", "setIntentParam", "", "g", "Ljava/lang/String;", "getVstId", "()Ljava/lang/String;", "setVstId", "(Ljava/lang/String;)V", "vstId", "Lwq4/td2;", "h", "Lwq4/td2;", "getActivityEvent", "()Lwq4/td2;", "setActivityEvent", "(Lwq4/td2;)V", "activityEvent", "Lb32/s1;", "i", "Lb32/s1;", "getContact", "()Lb32/s1;", "setContact", "(Lb32/s1;)V", "contact", "Lwq4/xw0;", "t", "Lwq4/xw0;", "getActivityWordingInfo", "()Lwq4/xw0;", "setActivityWordingInfo", "(Lwq4/xw0;)V", "activityWordingInfo", "", "u", "J", "getActivityTopicId", "()J", "setActivityTopicId", "(J)V", "activityTopicId", BaseSwitches.V, "getDisplayMask", "setDisplayMask", "displayMask", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderExtendActivityView extends FrameLayout {
    public final View.OnClickListener A;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f123228d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f123229e;

    /* renamed from: f, reason: collision with root package name */
    public w2 f123230f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public String vstId;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public td2 activityEvent;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public b32.s1 contact;

    /* renamed from: m, reason: collision with root package name */
    public int f123234m;

    /* renamed from: n, reason: collision with root package name */
    public String f123235n;

    /* renamed from: o, reason: collision with root package name */
    public String f123236o;

    /* renamed from: p, reason: collision with root package name */
    public String f123237p;

    /* renamed from: q, reason: collision with root package name */
    public String f123238q;

    /* renamed from: r, reason: collision with root package name */
    public String f123239r;

    /* renamed from: s, reason: collision with root package name */
    public String f123240s;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public xw0 activityWordingInfo;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public long activityTopicId;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public long displayMask;

    /* renamed from: w, reason: collision with root package name */
    public long f123244w;

    /* renamed from: x, reason: collision with root package name */
    public String f123245x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f123246y;

    /* renamed from: z, reason: collision with root package name */
    public String f123247z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderExtendActivityView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.vstId = "";
        this.activityEvent = new td2();
        this.f123234m = 100;
        this.f123235n = "";
        this.f123236o = "";
        this.f123237p = "";
        this.f123238q = "";
        this.f123239r = "";
        this.f123240s = "";
        this.f123245x = "";
        this.f123246y = true;
        this.f123247z = "";
        y7 y7Var = new y7(this);
        this.A = y7Var;
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.b5h, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.kzu);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f123228d = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.e1j);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = viewInflate.findViewById(R.id.f39298hq);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f123229e = (WeImageView) viewFindViewById3;
        setOnClickListener(y7Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setEnable(boolean z16) {
        this.f123246y = z16;
        setAlpha(1.0f);
        setOnClickListener(this.A);
    }

    public final void b(Intent intent, int i16) {
        kotlin.jvm.internal.o.g(intent, "intent");
        if ((intent.hasExtra("key_topic_id") && (i16 == 101 || i16 == 102)) || i16 == 100) {
            this.f123234m = i16;
            this.f123245x = intent.getStringExtra("key_nick_name");
            this.f123237p = intent.getStringExtra("key_activity_name");
            this.f123240s = intent.getStringExtra("key_activity_desc");
            this.displayMask = intent.getLongExtra("key_activity_display_mask", 0L);
            this.f123238q = intent.getStringExtra("key_nick_name");
            byte[] byteArrayExtra = intent.getByteArrayExtra("key_wording_info");
            if (byteArrayExtra != null) {
                xw0 xw0Var = new xw0();
                try {
                    xw0Var.parseFrom(byteArrayExtra);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    xw0Var = null;
                }
                this.activityWordingInfo = xw0Var;
            }
            this.f123239r = intent.getStringExtra("key_avatar_url");
            this.activityTopicId = intent.getLongExtra("key_topic_id", 0L);
            this.f123244w = intent.getLongExtra("key_activity_end_time", 0L);
            String stringExtra = intent.getStringExtra("key_activity_src_type");
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.f123247z = stringExtra;
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String strA = j42.h.a(context, this.f123244w * 1000, R.string.cmw);
            if (this.f123244w != 0) {
                c(this.f123237p, strA, this.f123245x, i16);
            } else {
                c(this.f123237p, null, this.f123245x, i16);
            }
            if (i16 != 100) {
                int i17 = i16 == 102 ? 1 : 2;
                fk2.k2 k2Var = fk2.k2.f230402a;
                String strT = ah0.v.t(this.activityTopicId);
                FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
                if (finderFeedReportObject != null) {
                    finderFeedReportObject.setTopicActivityId(strT);
                    finderFeedReportObject.setTopicActivityType(i17);
                }
            }
            if (i16 == 101) {
                this.f123235n = intent.getStringExtra("key_activity_local_cover_url");
                this.f123236o = intent.getStringExtra("key_cover_url");
            } else if (i16 != 102) {
                this.f123235n = "";
                this.f123236o = "";
            } else {
                this.f123236o = intent.getStringExtra("key_cover_url");
            }
        }
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        String strE = np2.c.e(context2);
        if ((strE.length() > 0) && this.f123234m == 100) {
            bv4.m mVarC = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ap.m0.j((ap.i) mVarC, strE, null, null, null, 0L, 1, new w7(this), new x7(this), 30, null);
        }
    }

    public final void c(String str, String str2, String str3, int i16) throws Resources.NotFoundException {
        TextView textView = this.f123228d;
        if (i16 == 101 || i16 == 102) {
            if (j42.v.c(this.displayMask)) {
                str = textView.getContext().getResources().getString(R.string.ndk, str3, str);
            }
            textView.setText(str);
            textView.setTextColor(textView.getResources().getColor(R.color.f35342m));
        } else {
            textView.setText(textView.getResources().getText(R.string.cjn));
            textView.setTextColor(textView.getResources().getColor(R.color.FG_0));
        }
        WeImageView weImageView = this.f123229e;
        if (i16 == 101 || i16 == 102) {
            weImageView.setIconColor(weImageView.getResources().getColor(R.color.f35342m));
            weImageView.setImageResource(R.raw.finder_filled_activity);
        } else {
            weImageView.setIconColor(weImageView.getResources().getColor(R.color.FG_0));
            weImageView.setImageResource(R.raw.finder_outlined_activity);
        }
    }

    public final void d() {
        if (this.f123230f == null) {
            w2 w2Var = new w2(getContext());
            w2Var.f(R.layout.adl);
            RelativeLayout relativeLayout = (RelativeLayout) w2Var.f125216f.findViewById(R.id.e8z);
            if (this.f123246y) {
                TextView textView = (TextView) w2Var.f125216f.findViewById(R.id.f39292hk);
                TextView textView2 = (TextView) w2Var.f125216f.findViewById(R.id.f39291hj);
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin = is4.a.b(getContext(), 4);
                layoutParams2.bottomMargin = is4.a.b(getContext(), 4);
                textView.setLayoutParams(layoutParams2);
                textView.setTextColor(getResources().getColor(R.color.FG_0));
                textView.setAlpha(1.0f);
                textView2.setVisibility(8);
                relativeLayout.setBackground(getContext().getResources().getDrawable(R.drawable.f38320vj));
            }
            w2Var.f125216f.findViewById(R.id.e8z).setOnClickListener(new z7(this, w2Var));
            w2Var.f125216f.findViewById(R.id.e9a).setOnClickListener(new a8(this, w2Var));
            w2Var.f125216f.findViewById(R.id.f40997e95).setOnClickListener(new b8(w2Var));
            w2Var.f125225r = new c8(this);
            this.f123230f = w2Var;
        }
        w2 w2Var2 = this.f123230f;
        if (w2Var2 == null || w2Var2.e()) {
            return;
        }
        w2Var2.i();
    }

    public final td2 getActivityEvent() {
        td2 td2Var = this.activityEvent;
        td2Var.set(0, Long.valueOf(this.activityTopicId));
        String str = this.f123237p;
        if (str == null) {
            str = "";
        }
        td2Var.set(1, str);
        String str2 = this.f123238q;
        td2Var.set(2, str2 != null ? str2 : "");
        td2Var.set(4, this.activityWordingInfo);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ExtendActivityView", "get activityEvent " + this.activityEvent.getString(1) + " eventTopicId:" + this.activityEvent.getLong(0), null);
        return this.activityEvent;
    }

    public final long getActivityTopicId() {
        return this.activityTopicId;
    }

    public final xw0 getActivityWordingInfo() {
        return this.activityWordingInfo;
    }

    public final b32.s1 getContact() {
        return this.contact;
    }

    public final long getDisplayMask() {
        return this.displayMask;
    }

    public final String getVstId() {
        return this.vstId;
    }

    public final void setActivityEvent(td2 td2Var) {
        kotlin.jvm.internal.o.g(td2Var, "<set-?>");
        this.activityEvent = td2Var;
    }

    public final void setActivityTopicId(long j16) {
        this.activityTopicId = j16;
    }

    public final void setActivityWordingInfo(xw0 xw0Var) {
        this.activityWordingInfo = xw0Var;
    }

    public final void setContact(b32.s1 s1Var) {
        this.contact = s1Var;
    }

    public final void setDisplayMask(long j16) {
        this.displayMask = j16;
    }

    public final void setIntentParam(Intent intent) {
        String strG0;
        String avatarUrl;
        byte[] byteArray;
        if (intent != null) {
            b32.s1 s1Var = this.contact;
            String str = s1Var != null ? s1Var.field_username : null;
            if (str == null) {
                str = "";
            }
            intent.putExtra("key_user_name", str);
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f123238q)) {
                b32.s1 s1Var2 = this.contact;
                strG0 = s1Var2 != null ? s1Var2.G0() : "";
            } else {
                strG0 = this.f123238q;
            }
            intent.putExtra("key_nick_name", strG0);
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f123239r)) {
                b32.s1 s1Var3 = this.contact;
                avatarUrl = s1Var3 != null ? s1Var3.getAvatarUrl() : "";
            } else {
                avatarUrl = this.f123239r;
            }
            intent.putExtra("key_avatar_url", avatarUrl);
            intent.putExtra("key_topic_id", this.activityTopicId);
            String str2 = this.f123237p;
            if (str2 == null) {
                str2 = "";
            }
            intent.putExtra("key_activity_name", str2);
            String str3 = this.f123240s;
            if (str3 == null) {
                str3 = "";
            }
            intent.putExtra("key_activity_desc", str3);
            intent.putExtra("key_activity_display_mask", this.displayMask);
            intent.putExtra("key_activity_end_time", this.f123244w);
            intent.putExtra("key_activity_src_type", this.f123247z);
            xw0 xw0Var = this.activityWordingInfo;
            if (xw0Var != null && (byteArray = xw0Var.toByteArray()) != null) {
                intent.putExtra("key_wording_info", byteArray);
            }
            int i16 = this.f123234m;
            if (i16 == 101) {
                String str4 = this.f123235n;
                if (str4 == null) {
                    str4 = "";
                }
                intent.putExtra("key_activity_local_cover_url", str4);
                String str5 = this.f123236o;
                intent.putExtra("key_cover_url", str5 != null ? str5 : "");
            } else if (i16 == 102) {
                String str6 = this.f123236o;
                intent.putExtra("key_cover_url", str6 != null ? str6 : "");
                intent.putExtra("key_is_from_post", true);
            }
            intent.putExtra("key_activity_type", this.f123234m);
            intent.putExtra("vst_id", this.vstId);
        }
    }

    public final void setVstId(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.vstId = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderExtendActivityView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.vstId = "";
        this.activityEvent = new td2();
        this.f123234m = 100;
        this.f123235n = "";
        this.f123236o = "";
        this.f123237p = "";
        this.f123238q = "";
        this.f123239r = "";
        this.f123240s = "";
        this.f123245x = "";
        this.f123246y = true;
        this.f123247z = "";
        y7 y7Var = new y7(this);
        this.A = y7Var;
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.b5h, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.kzu);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f123228d = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.e1j);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = viewInflate.findViewById(R.id.f39298hq);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f123229e = (WeImageView) viewFindViewById3;
        setOnClickListener(y7Var);
    }
}
