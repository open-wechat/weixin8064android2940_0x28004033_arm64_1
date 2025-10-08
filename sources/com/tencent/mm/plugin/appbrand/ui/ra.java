package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class ra implements com.tencent.mm.plugin.appbrand.jsapi.auth.entity.n {

    /* renamed from: a */
    public final /* synthetic */ AppBrandUserInfoAuthorizeUI f84762a;

    /* renamed from: b */
    public final /* synthetic */ String f84763b;

    public ra(AppBrandUserInfoAuthorizeUI appBrandUserInfoAuthorizeUI, String str) {
        this.f84762a = appBrandUserInfoAuthorizeUI;
        this.f84763b = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.n
    public void a(com.tencent.mm.plugin.appbrand.jsapi.auth.entity.m action) {
        kotlin.jvm.internal.o.g(action, "action");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.n
    public void b(List items) {
        kotlin.jvm.internal.o.g(items, "items");
        AppBrandUserInfoAuthorizeUI appBrandUserInfoAuthorizeUI = this.f84762a;
        if (appBrandUserInfoAuthorizeUI.f84220f == null) {
            appBrandUserInfoAuthorizeUI.f84220f = new ArrayList(items);
        }
        ((ArrayList) appBrandUserInfoAuthorizeUI.f84219e).clear();
        ((ArrayList) appBrandUserInfoAuthorizeUI.f84219e).addAll(items);
        RecyclerView recyclerView = appBrandUserInfoAuthorizeUI.f84227p;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("userInfoList");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.n
    public void c(boolean z16, boolean z17, String limitWording, String avatarWording, com.tencent.mm.plugin.appbrand.jsapi.auth.entity.o goAddUserPage) {
        kotlin.jvm.internal.o.g(limitWording, "limitWording");
        kotlin.jvm.internal.o.g(avatarWording, "avatarWording");
        kotlin.jvm.internal.o.g(goAddUserPage, "goAddUserPage");
        AppBrandUserInfoAuthorizeUI appBrandUserInfoAuthorizeUI = this.f84762a;
        TextView textView = (TextView) appBrandUserInfoAuthorizeUI.findViewById(R.id.ouy);
        View viewFindViewById = appBrandUserInfoAuthorizeUI.findViewById(R.id.cm_);
        if (!z16 && !z17) {
            textView.setVisibility(8);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandUserInfoAuthorizeUI$onCreate$6", "updateAddNewAvatarEntry", "(ZZLjava/lang/String;Ljava/lang/String;Lcom/tencent/mm/plugin/appbrand/jsapi/auth/entity/IUserInfoListOperationController$WxaUserInfoGoAddUserPageDelegate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/appbrand/ui/AppBrandUserInfoAuthorizeUI$onCreate$6", "updateAddNewAvatarEntry", "(ZZLjava/lang/String;Ljava/lang/String;Lcom/tencent/mm/plugin/appbrand/jsapi/auth/entity/IUserInfoListOperationController$WxaUserInfoGoAddUserPageDelegate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (z16) {
            textView.setVisibility(8);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandUserInfoAuthorizeUI$onCreate$6", "updateAddNewAvatarEntry", "(ZZLjava/lang/String;Ljava/lang/String;Lcom/tencent/mm/plugin/appbrand/jsapi/auth/entity/IUserInfoListOperationController$WxaUserInfoGoAddUserPageDelegate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/appbrand/ui/AppBrandUserInfoAuthorizeUI$onCreate$6", "updateAddNewAvatarEntry", "(ZZLjava/lang/String;Ljava/lang/String;Lcom/tencent/mm/plugin/appbrand/jsapi/auth/entity/IUserInfoListOperationController$WxaUserInfoGoAddUserPageDelegate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            textView.setVisibility(0);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandUserInfoAuthorizeUI$onCreate$6", "updateAddNewAvatarEntry", "(ZZLjava/lang/String;Ljava/lang/String;Lcom/tencent/mm/plugin/appbrand/jsapi/auth/entity/IUserInfoListOperationController$WxaUserInfoGoAddUserPageDelegate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/appbrand/ui/AppBrandUserInfoAuthorizeUI$onCreate$6", "updateAddNewAvatarEntry", "(ZZLjava/lang/String;Ljava/lang/String;Lcom/tencent/mm/plugin/appbrand/jsapi/auth/entity/IUserInfoListOperationController$WxaUserInfoGoAddUserPageDelegate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        viewFindViewById.setOnClickListener(new qa(goAddUserPage, appBrandUserInfoAuthorizeUI, this.f84763b));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.n
    public String getAppId() {
        return this.f84763b;
    }
}
