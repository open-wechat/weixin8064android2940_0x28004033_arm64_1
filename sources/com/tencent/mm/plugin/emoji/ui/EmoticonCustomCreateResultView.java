package com.tencent.mm.plugin.emoji.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.emoji.view.AbsEmojiView;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.WeakHashMap;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/EmoticonCustomCreateResultView;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmoticonCustomCreateResultView extends MMActivity {

    /* renamed from: f, reason: collision with root package name */
    public boolean f92462f;

    /* renamed from: h, reason: collision with root package name */
    public WeButton f92464h;

    /* renamed from: i, reason: collision with root package name */
    public WeButton f92465i;

    /* renamed from: m, reason: collision with root package name */
    public AbsEmojiView f92466m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f92467n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f92468o;

    /* renamed from: p, reason: collision with root package name */
    public EmojiInfo f92469p;

    /* renamed from: e, reason: collision with root package name */
    public String f92461e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f92463g = "";

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34702dd);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dq_;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
        setActionbarColor(getResources().getColor(R.color.f35332c));
        hideActionbarLine();
        String stringExtra = getIntent().getStringExtra("md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f92461e = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("edie_session_id");
        this.f92463g = stringExtra2 != null ? stringExtra2 : "";
        this.f92462f = getIntent().getBooleanExtra("add_exceed_limit", false);
        View viewFindViewById = findViewById(R.id.rjc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f92466m = (AbsEmojiView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.rjf);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f92464h = (WeButton) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.rjb);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f92465i = (WeButton) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.rje);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f92467n = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.rjd);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById5;
        this.f92468o = textView;
        if (this.f92462f) {
            textView.setVisibility(0);
            WeButton weButton = this.f92465i;
            if (weButton == null) {
                kotlin.jvm.internal.o.o("doneBtn");
                throw null;
            }
            weButton.setVisibility(8);
            TextView textView2 = this.f92467n;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("titleView");
                throw null;
            }
            textView2.setText(getString(R.string.cw7));
            TextView textView3 = this.f92468o;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("hintView");
                throw null;
            }
            textView3.setText(getString(R.string.f45675cx4));
            setBackBtn(new j3(this), R.raw.xmark_medium);
        } else {
            TextView textView4 = this.f92467n;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("titleView");
                throw null;
            }
            textView4.setText(getString(R.string.cvr));
            TextView textView5 = this.f92468o;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("hintView");
                throw null;
            }
            textView5.setVisibility(8);
            setBackBtnVisible(false);
        }
        WeButton weButton2 = this.f92465i;
        if (weButton2 == null) {
            kotlin.jvm.internal.o.o("doneBtn");
            throw null;
        }
        weButton2.setEnabled(false);
        WeButton weButton3 = this.f92464h;
        if (weButton3 == null) {
            kotlin.jvm.internal.o.o("sendBtn");
            throw null;
        }
        weButton3.setEnabled(false);
        WeButton weButton4 = this.f92465i;
        if (weButton4 == null) {
            kotlin.jvm.internal.o.o("doneBtn");
            throw null;
        }
        weButton4.setOnClickListener(new k3(this));
        WeButton weButton5 = this.f92464h;
        if (weButton5 == null) {
            kotlin.jvm.internal.o.o("sendBtn");
            throw null;
        }
        weButton5.setOnClickListener(new l3(this));
        AbsEmojiView absEmojiView = this.f92466m;
        if (absEmojiView == null) {
            kotlin.jvm.internal.o.o("emojiView");
            throw null;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.x0.s(absEmojiView, 2);
        AbsEmojiView absEmojiView2 = this.f92466m;
        if (absEmojiView2 == null) {
            kotlin.jvm.internal.o.o("emojiView");
            throw null;
        }
        absEmojiView2.setStatusListener(new m3(this));
        new cq.a(1, 0, ph5.b0.c(this.f92461e), null, null, 26, null).j().K(new n3(this));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.AddEmojFeedbackEnsurePage);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Rd(this, "AddEmojFeedbackEnsurePage");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).xd(this, 12, 10, false);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(this, "editstickersessionid", this.f92463g);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(this, "result", Integer.valueOf(this.f92462f ? 1 : 0));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(this, "emojmd5", this.f92461e);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        WeButton weButton6 = this.f92465i;
        if (weButton6 == null) {
            kotlin.jvm.internal.o.o("doneBtn");
            throw null;
        }
        ((kq1.a) vVar).xd(weButton6, 8, 10, false);
        lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
        WeButton weButton7 = this.f92465i;
        if (weButton7 == null) {
            kotlin.jvm.internal.o.o("doneBtn");
            throw null;
        }
        ((kq1.a) vVar2).pe(weButton7, "emojfeedback_finsh");
        lq1.v vVar3 = (lq1.v) bv4.n0.c(lq1.v.class);
        WeButton weButton8 = this.f92464h;
        if (weButton8 == null) {
            kotlin.jvm.internal.o.o("sendBtn");
            throw null;
        }
        ((kq1.a) vVar3).xd(weButton8, 8, 10, false);
        lq1.v vVar4 = (lq1.v) bv4.n0.c(lq1.v.class);
        WeButton weButton9 = this.f92464h;
        if (weButton9 != null) {
            ((kq1.a) vVar4).pe(weButton9, "emojfeedback_forward");
        } else {
            kotlin.jvm.internal.o.o("sendBtn");
            throw null;
        }
    }
}
