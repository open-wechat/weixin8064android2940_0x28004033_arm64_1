package com.tencent.mm.plugin.textstatus.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StatusExptSwitchChangeEvent;
import com.tencent.mm.autogen.events.StatusIconConfigUpdateEvent;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;

@tw4.a(32)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\r\u000eB\u0007\u00a2\u0006\u0004\b\u000b\u0010\fR$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Ly45/v;", "Landroid/view/View;", "f", "Landroid/view/View;", "getLayoutContent", "()Landroid/view/View;", "setLayoutContent", "(Landroid/view/View;)V", "layoutContent", "<init>", "()V", "com/tencent/mm/plugin/textstatus/ui/x4", "com/tencent/mm/plugin/textstatus/ui/y4", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class TextStatusDoWhatActivity extends MMSecDataActivity implements y45.v {
    public static final x4 D = new x4(null);
    public final y4 A;
    public View B;
    public TextView C;

    /* renamed from: e, reason: collision with root package name */
    public WxRecyclerView f163574e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public View layoutContent;

    /* renamed from: g, reason: collision with root package name */
    public boolean f163576g;

    /* renamed from: i, reason: collision with root package name */
    public a64.d f163578i;

    /* renamed from: m, reason: collision with root package name */
    public s44.d1 f163579m;

    /* renamed from: q, reason: collision with root package name */
    public final TextStatusDoWhatActivity$configUpdateListener$1 f163583q;

    /* renamed from: r, reason: collision with root package name */
    public final TextStatusDoWhatActivity$statusExptSwitchChangeEventListener$1 f163584r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f163585s;

    /* renamed from: t, reason: collision with root package name */
    public HashMap f163586t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f163587u;

    /* renamed from: v, reason: collision with root package name */
    public final g5 f163588v;

    /* renamed from: w, reason: collision with root package name */
    public final int f163589w;

    /* renamed from: x, reason: collision with root package name */
    public View f163590x;

    /* renamed from: y, reason: collision with root package name */
    public EditText f163591y;

    /* renamed from: z, reason: collision with root package name */
    public WeImageView f163592z;

    /* renamed from: h, reason: collision with root package name */
    public String f163577h = "";

    /* renamed from: n, reason: collision with root package name */
    public boolean f163580n = true;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f163581o = oh5.h.a(new z4(this));

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f163582p = oh5.h.a(new a5(this));

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.textstatus.ui.TextStatusDoWhatActivity$configUpdateListener$1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.plugin.textstatus.ui.TextStatusDoWhatActivity$statusExptSwitchChangeEventListener$1] */
    public TextStatusDoWhatActivity() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f163583q = new IListener<StatusIconConfigUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.textstatus.ui.TextStatusDoWhatActivity$configUpdateListener$1
            {
                this.__eventId = -1315263948;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                StatusIconConfigUpdateEvent event = (StatusIconConfigUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                TextStatusDoWhatActivity textStatusDoWhatActivity = this.f163593d;
                ((rd5.t0) rd5.t0.f344539d).B(new b5(event, textStatusDoWhatActivity));
                return false;
            }
        };
        this.f163584r = new IListener<StatusExptSwitchChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.textstatus.ui.TextStatusDoWhatActivity$statusExptSwitchChangeEventListener$1
            {
                this.__eventId = -926402883;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                StatusExptSwitchChangeEvent event = (StatusExptSwitchChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                String str = event.f52205g.f214187a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivity", "statusExptSwitchChangeEventListener callback: %s", str);
                if (!str.equals("ACTION_NEED_HANDLE_LAST_RESP")) {
                    return false;
                }
                this.f163594d.f163587u = true;
                return false;
            }
        };
        this.f163585s = new ArrayList();
        this.f163588v = new g5(this);
        this.f163589w = 10;
        this.A = new y4(this);
    }

    public static final void L6(TextStatusDoWhatActivity textStatusDoWhatActivity, String str) {
        if (!textStatusDoWhatActivity.f163576g) {
            Intent intent = new Intent();
            intent.putExtra("STATUS_TYPE_CUSTOM_TITLE", textStatusDoWhatActivity.f163577h);
            intent.putExtra("STATUS_TYPE_IMG", str);
            s44.d1 d1Var = textStatusDoWhatActivity.f163579m;
            intent.putExtra("ClkCustomIconCount", d1Var != null ? d1Var.f218989p : 0);
            s44.d1 d1Var2 = textStatusDoWhatActivity.f163579m;
            intent.putExtra("CustomTitleTooLongCount", d1Var2 != null ? d1Var2.f218990q : 0);
            intent.putExtra("ACTION_NEED_HANDLE_LAST_RESP", textStatusDoWhatActivity.f163587u);
            textStatusDoWhatActivity.setResult(-1, intent);
            textStatusDoWhatActivity.f163580n = false;
            textStatusDoWhatActivity.finish();
            textStatusDoWhatActivity.getContext().overridePendingTransition(0, R.anim.f34702dd);
            return;
        }
        s44.d1 d1Var3 = textStatusDoWhatActivity.f163579m;
        if (d1Var3 != null) {
            d1Var3.f218980d.f219018g.f219264e = str;
        } else {
            d1Var3 = new s44.d1();
            d1Var3.f218980d.f219018g.f219264e = str;
            d1Var3.f218986m = 0L;
            d1Var3.f218984h = "";
            d1Var3.f218985i = 0L;
            d1Var3.f218987n = 0;
            d1Var3.f218988o = 0;
        }
        s44.d1 d1Var4 = d1Var3;
        if (kotlin.jvm.internal.o.b(str, "userdefine")) {
            d1Var4.f218980d.f219018g.f219268i = textStatusDoWhatActivity.f163577h;
        }
        TextStatusEditActivity.f163629p2.a(textStatusDoWhatActivity, d1Var4, true, textStatusDoWhatActivity.f163587u, (ResultReceiver) textStatusDoWhatActivity.getIntent().getParcelableExtra("CALLBACK"));
        rd5.u0 u0Var = rd5.t0.f344539d;
        c5 c5Var = new c5(textStatusDoWhatActivity);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(c5Var, 50L, false);
    }

    @Override // y45.v
    public void C2(boolean z16, int i16) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (z16) {
            View view = this.f163590x;
            Object layoutParams = view != null ? view.getLayoutParams() : null;
            marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = i16;
                View view2 = this.f163590x;
                if (view2 == null) {
                    return;
                }
                view2.setLayoutParams(marginLayoutParams);
                return;
            }
            return;
        }
        View view3 = this.f163590x;
        Object layoutParams2 = view3 != null ? view3.getLayoutParams() : null;
        marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = 0;
            View view4 = this.f163590x;
            if (view4 == null) {
                return;
            }
            view4.setLayoutParams(marginLayoutParams);
        }
    }

    public final void M6() {
        Editable text;
        CharSequence charSequenceQ0;
        View view = this.f163590x;
        Button button = view != null ? (Button) view.findViewById(R.id.b0z) : null;
        if (button == null) {
            return;
        }
        EditText editText = this.f163591y;
        button.setEnabled(((editText == null || (text = editText.getText()) == null || (charSequenceQ0 = wk5.n0.q0(text)) == null) ? 0 : charSequenceQ0.length()) > 0);
    }

    public final View N6() {
        Object value = ((oh5.n) this.f163581o).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void O6() {
        View view = this.f163590x;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity", "hideCustomDialog", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity", "hideCustomDialog", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.B;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity", "hideCustomDialog", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity", "hideCustomDialog", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        EditText editText = this.f163591y;
        if (editText != null) {
            editText.setText("");
        }
        hideVKB();
    }

    public final HashMap P6(ArrayList arrayList) {
        a64.d dVar;
        String str;
        String str2;
        if (arrayList.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c75.c cVar = (c75.c) it.next();
            if ((cVar instanceof a64.d) && (str = (dVar = (a64.d) cVar).f1452d) != null && (str2 = dVar.f1453e) != null) {
                map.put(str, str2);
            }
        }
        return map;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (this.f163580n) {
            if (this.f163576g) {
                f64.o.f226133a.e(this.f163579m, 3L);
                ResultReceiver resultReceiver = (ResultReceiver) ((oh5.n) this.f163582p).getValue();
                if (resultReceiver != null) {
                    resultReceiver.send(0, null);
                }
            }
            Intent intent = new Intent();
            s44.d1 d1Var = this.f163579m;
            intent.putExtra("ClkCustomIconCount", d1Var != null ? d1Var.f218989p : 0);
            s44.d1 d1Var2 = this.f163579m;
            intent.putExtra("CustomTitleTooLongCount", d1Var2 != null ? d1Var2.f218990q : 0);
            setResult(0, intent);
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public int getCustomBounceId() {
        return R.id.m8v;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45553cz3;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        View view = this.f163590x;
        boolean z16 = false;
        if (view != null && view.getVisibility() == 0) {
            z16 = true;
        }
        if (z16) {
            O6();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        e64.b0 b0Var;
        qo4.l1.f(this);
        super.onCreate(bundle);
        setActionbarColor(0);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        s35.n.e(getWindow());
        setNavigationbarColor(getResources().getColor(R.color.a9e));
        setMMTitle("");
        hideActionbarLine();
        hideActionBarOperationArea();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        this.f163574e = (WxRecyclerView) findViewById(R.id.m8v);
        this.layoutContent = findViewById(R.id.hw8);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("SET_TEXT_PARAMS");
        if (byteArrayExtra != null) {
            s44.d1 d1Var = new s44.d1();
            d1Var.parseFrom(byteArrayExtra);
            this.f163579m = d1Var;
        }
        if (this.f163579m == null) {
            this.f163579m = new s44.d1();
        }
        s44.d1 d1Var2 = this.f163579m;
        if (d1Var2 != null && (b0Var = d1Var2.f218980d) != null) {
            b0Var.f219029u = p64.z0.f325517a.f(b0Var.f219029u);
        }
        s44.d1 d1Var3 = this.f163579m;
        if (d1Var3 == null) {
            finish();
            return;
        }
        String stringExtra = getIntent().getStringExtra("KEY_CUSTOM_TITLE");
        this.f163577h = stringExtra != null ? stringExtra : "";
        d1Var3.f218986m = nt0.kc.c();
        e64.b0 b0Var2 = d1Var3.f218980d;
        p64.z0 z0Var = p64.z0.f325517a;
        b0Var2.f219032x = z0Var.a(getIntent().getIntExtra("KEY_DEFAULT_BACKGROUND_ID", z0Var.c()));
        this.f163576g = getIntent().getBooleanExtra("KEY_IS_ENTER", false);
        Bitmap bitmapX = com.tencent.mm.sdk.platformtools.x.X(z0Var.b(d1Var3.f218980d.f219032x));
        View view = this.layoutContent;
        if (view != null) {
            view.setBackground(new BitmapDrawable(getResources(), bitmapX));
        }
        ArrayList arrayList = this.f163585s;
        arrayList.addAll(p64.i.a().g());
        WxRecyclerView wxRecyclerView = this.f163574e;
        if (wxRecyclerView != null) {
            wxRecyclerView.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.textstatus.ui.TextStatusDoWhatActivity$buildItemConverts$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    return type != -1 ? type != 1 ? new com.tencent.mm.plugin.textstatus.convert.dowhat.m(this.this$0.f163588v) : new com.tencent.mm.plugin.textstatus.convert.dowhat.j() : new com.tencent.mm.plugin.textstatus.convert.dowhat.k();
                }
            }, arrayList, false));
        }
        this.f163586t = P6(arrayList);
        int iMin = Math.min(getWindowManager().getDefaultDisplay().getWidth(), getWindowManager().getDefaultDisplay().getHeight());
        WxRecyclerView wxRecyclerView2 = this.f163574e;
        int paddingLeft = iMin - (wxRecyclerView2 != null ? wxRecyclerView2.getPaddingLeft() : 0);
        WxRecyclerView wxRecyclerView3 = this.f163574e;
        int paddingRight = paddingLeft - (wxRecyclerView3 != null ? wxRecyclerView3.getPaddingRight() : 0);
        float dimension = getResources().getDimension(R.dimen.abd);
        kotlin.jvm.internal.e0 e0Var = new kotlin.jvm.internal.e0();
        float dimension2 = getResources().getDimension(R.dimen.abc);
        e0Var.f292774d = dimension2;
        float f16 = (paddingRight + dimension2) / (dimension + dimension2);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, (int) f16);
        h0Var.f292782d = gridLayoutManager;
        gridLayoutManager.B = new d5(this, h0Var);
        WxRecyclerView wxRecyclerView4 = this.f163574e;
        if (wxRecyclerView4 != null) {
            wxRecyclerView4.setLayoutManager((RecyclerView.LayoutManager) h0Var.f292782d);
        }
        WxRecyclerView wxRecyclerView5 = this.f163574e;
        if (wxRecyclerView5 != null) {
            wxRecyclerView5.N(new e5(e0Var));
        }
        ViewGroup.LayoutParams layoutParams = N6().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams).topMargin = nk.h(getContext()) + lk.a(getContext(), 6);
        N6().setOnClickListener(new f5(this));
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_EDUCATION_FLAG_INT;
        boolean z16 = r2VarD.r(y2Var, 1) == 1;
        com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_NEW_TIPS_SHOW_BOOLEAN;
        boolean zO = r2VarD2.o(y2Var2, false);
        if (z16 && !zO) {
            s44.d1 d1Var4 = this.f163579m;
            if (d1Var4 != null) {
                d1Var4.f218987n = 1;
            }
            View viewFindViewById = findViewById(R.id.d9q);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity", "showEducationLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity", "showEducationLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            WxRecyclerView wxRecyclerView6 = this.f163574e;
            if (wxRecyclerView6 != null) {
                wxRecyclerView6.setVisibility(8);
            }
            View viewN6 = N6();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN6, arrayList3.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity", "showEducationLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN6.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN6, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity", "showEducationLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rg0.j1.u().d().x(y2Var2, Boolean.TRUE);
            rg0.j1.u().d().x(y2Var, 0);
            findViewById(R.id.d9o).setOnClickListener(new k5(this));
        }
        alive();
        alive();
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.TextStatusDoWhatActivity)).sd(this, qq1.a.TextState);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f163587u && this.f163580n) {
            p64.i.a().u();
        }
        dead();
        dead();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    public final void setLayoutContent(View view) {
        this.layoutContent = view;
    }
}
