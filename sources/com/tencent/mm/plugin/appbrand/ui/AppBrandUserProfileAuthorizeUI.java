package com.tencent.mm.plugin.appbrand.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.auth.entity.MMUserAvatarInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/AppBrandUserProfileAuthorizeUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AppBrandUserProfileAuthorizeUI extends MMActivity {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f84229r = 0;

    /* renamed from: f, reason: collision with root package name */
    public List f84231f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f84232g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f84233h;

    /* renamed from: i, reason: collision with root package name */
    public int f84234i;

    /* renamed from: m, reason: collision with root package name */
    public MMSwitchBtn f84235m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f84236n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.jsapi.auth.entity.m0 f84237o;

    /* renamed from: p, reason: collision with root package name */
    public RecyclerView f84238p;

    /* renamed from: e, reason: collision with root package name */
    public final List f84230e = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public String f84239q = "";

    public final void K6(boolean z16) {
        View viewFindViewById = findViewById(R.id.oux);
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandUserProfileAuthorizeUI", "showUserInfoPanel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/appbrand/ui/AppBrandUserProfileAuthorizeUI", "showUserInfoPanel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        boolean z16;
        Intent intent = new Intent();
        List list = this.f84231f;
        List list2 = this.f84230e;
        boolean z17 = true;
        if (list != null && list.size() == ((ArrayList) list2).size()) {
            Iterator it = ((ArrayList) list2).iterator();
            boolean z18 = false;
            while (it.hasNext()) {
                wd1.h1 h1Var = (wd1.h1) it.next();
                List list3 = this.f84231f;
                if (list3 != null) {
                    Iterator it5 = list3.iterator();
                    z16 = false;
                    while (it5.hasNext()) {
                        if (h1Var.f390668h == ((wd1.h1) it5.next()).f390668h) {
                            z16 = true;
                        }
                    }
                } else {
                    z16 = false;
                }
                if (!z16) {
                    z18 = true;
                }
            }
            z17 = z18;
        }
        intent.putExtra("key_result_user_info_list_been_modified", z17);
        intent.putExtra("key_result_is_open", this.f84232g);
        intent.putExtra("key_result_selected_user_id", this.f84234i);
        setResult(-1, intent);
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44204he;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        com.tencent.mm.plugin.appbrand.jsapi.auth.entity.m0 m0Var = this.f84237o;
        if (m0Var == null) {
            kotlin.jvm.internal.o.o("wxaUserInfoListOperationController");
            throw null;
        }
        o55.r rVar = m0Var.f75062i;
        if (rVar != null) {
            rVar.a();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new bb(this));
        setMMTitle(R.string.a4r);
        Bundle extras = getIntent().getExtras();
        MMUserAvatarInfo mMUserAvatarInfo = extras != null ? (MMUserAvatarInfo) extras.getParcelable("key_user_info") : null;
        Bundle extras2 = getIntent().getExtras();
        String string = extras2 != null ? extras2.getString("key_app_id") : null;
        this.f84239q = string == null ? "" : string;
        Bundle extras3 = getIntent().getExtras();
        Boolean boolValueOf = extras3 != null ? Boolean.valueOf(extras3.getBoolean("key_is_state_open")) : null;
        boolean zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : false;
        this.f84232g = zBooleanValue;
        K6(zBooleanValue);
        if (mMUserAvatarInfo == null || string == null) {
            com.tencent.mm.sdk.platformtools.m2.j("AppBrandUserProfileAuthorizeUI", "WxaUserInfoData or appId is null, finish activity", null);
            finish();
            return;
        }
        this.f84234i = mMUserAvatarInfo.f75002g;
        View viewFindViewById = findViewById(R.id.f42221j91);
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) viewFindViewById;
        mMSwitchBtn.setCheck(this.f84232g);
        mMSwitchBtn.setSwitchListener(new cb(this));
        kotlin.jvm.internal.o.f(viewFindViewById, "apply(...)");
        this.f84235m = (MMSwitchBtn) viewFindViewById;
        TextView textView = (TextView) findViewById(R.id.mag);
        String string2 = mMUserAvatarInfo.f75008p;
        if (TextUtils.isEmpty(string2)) {
            string2 = getString(R.string.a4u);
        }
        textView.setText(string2);
        TextView textView2 = (TextView) findViewById(R.id.ou8);
        String str = mMUserAvatarInfo.f75007o;
        if (TextUtils.isEmpty(str)) {
            String string3 = getString(R.string.a4w);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            Object[] objArr = new Object[1];
            Bundle extras4 = getIntent().getExtras();
            String string4 = extras4 != null ? extras4.getString("key_nickname") : null;
            if (string4 == null) {
                string4 = "";
            }
            objArr[0] = string4;
            str = String.format(string3, Arrays.copyOf(objArr, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
        }
        textView2.setText(str);
        TextView textView3 = (TextView) findViewById(R.id.i3o);
        String string5 = mMUserAvatarInfo.f75009q;
        if (TextUtils.isEmpty(string5)) {
            string5 = getString(R.string.a4t);
        }
        textView3.setText(string5);
        View viewFindViewById2 = findViewById(R.id.ouq);
        ((RecyclerView) viewFindViewById2).setNestedScrollingEnabled(false);
        kotlin.jvm.internal.o.f(viewFindViewById2, "also(...)");
        this.f84238p = (RecyclerView) viewFindViewById2;
        com.tencent.mm.plugin.appbrand.jsapi.auth.entity.m0 m0Var = new com.tencent.mm.plugin.appbrand.jsapi.auth.entity.m0(this, mMUserAvatarInfo, "", new eb(this, string));
        this.f84237o = m0Var;
        m0Var.f75061h = new gb(this);
        wd1.r1 r1Var = new wd1.r1(this.f84230e);
        RecyclerView recyclerView = this.f84238p;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("userInfoList");
            throw null;
        }
        recyclerView.setAdapter(r1Var);
        RecyclerView recyclerView2 = this.f84238p;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("userInfoList");
            throw null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView3 = this.f84238p;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("userInfoList");
            throw null;
        }
        recyclerView3.setItemAnimator(null);
        r1Var.f390735f = new hb(this);
        r1Var.f390734e = new ib(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f84236n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }
}
