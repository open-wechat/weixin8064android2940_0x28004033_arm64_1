package jm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import bv4.n0;
import com.tencent.mm.chatroom.ui.GroupAdminManagerUI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import p53.j1;
import xp4.l3;

/* loaded from: classes.dex */
public class a extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ WeakReference f280929e;

    /* renamed from: f */
    public final /* synthetic */ Bundle f280930f;

    /* renamed from: g */
    public final /* synthetic */ Map f280931g;

    /* renamed from: h */
    public final /* synthetic */ WeakReference f280932h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, int i16, l3 l3Var, WeakReference weakReference, Bundle bundle, Map map, WeakReference weakReference2) {
        super(i16, l3Var);
        this.f280929e = weakReference;
        this.f280930f = bundle;
        this.f280931g = map;
        this.f280932h = weakReference2;
    }

    @Override // p53.a
    public void a(View view) {
        WeakReference weakReference = this.f280929e;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        String string = this.f280930f.getString("conv_talker_username");
        Context context = (Context) weakReference.get();
        Intent intent = new Intent(context, (Class<?>) GroupAdminManagerUI.class);
        intent.setFlags(32768);
        intent.putExtra("RoomInfo_Id", string);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/chatroom/manager/ChatroomNewXmlMgr$1", "onClickImp", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/chatroom/manager/ChatroomNewXmlMgr$1", "onClickImp", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ((a63.e) ((j1) n0.c(j1.class))).ga("link_admin_explain", this.f280931g, this.f280930f, this.f280929e, this.f280932h);
    }
}
