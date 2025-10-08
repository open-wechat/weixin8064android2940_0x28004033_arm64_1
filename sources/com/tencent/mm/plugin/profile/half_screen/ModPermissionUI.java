package com.tencent.mm.plugin.profile.half_screen;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PostSnsTagMemberOptionEvent;
import com.tencent.mm.autogen.events.SnsPermissionNotifyEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.profile.half_screen.permission_view.PermissionView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.r3;
import dl.hw;
import dl.qo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import nt0.b2;
import wq4.lq4;
import wq4.nq4;
import wq4.oq4;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/profile/half_screen/ModPermissionUI;", "Lcom/tencent/mm/plugin/profile/half_screen/BaseRemarkUI;", "Lcom/tencent/mm/plugin/profile/half_screen/permission_view/PermissionView;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ModPermissionUI extends BaseRemarkUI<PermissionView> implements com.tencent.mm.modelbase.u0 {

    /* renamed from: r, reason: collision with root package name */
    public int f144644r;

    /* renamed from: s, reason: collision with root package name */
    public r3 f144645s;

    /* renamed from: t, reason: collision with root package name */
    public int f144646t;

    /* renamed from: u, reason: collision with root package name */
    public final AtomicInteger f144647u = new AtomicInteger(0);

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public boolean M6() {
        PermissionView permissionView = (PermissionView) this.f144629i;
        boolean z16 = false;
        if (permissionView != null && this.f144644r == permissionView.getPermission()) {
            z16 = true;
        }
        return !z16;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public View O6(String username, d3 contact) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(contact, "contact");
        this.f144646t = getIntent().getIntExtra("sns_permission_block_scene", 0);
        PermissionView permissionView = new PermissionView(this, null, 0, 0);
        permissionView.d(contact);
        this.f144644r = permissionView.getPermission();
        permissionView.setOnChange(new o0(this));
        return permissionView;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public boolean Q6(d3 d3Var) throws Resources.NotFoundException {
        String str;
        PermissionView permissionView = (PermissionView) this.f144629i;
        if (permissionView == null || d3Var == null || (str = this.f144631n) == null) {
            return true;
        }
        m2.j("MicroMsg.ModPermissionUI", "save permission: " + permissionView.getPermission(), null);
        if ((permissionView.permission & 8) != 0) {
            permissionView.setPermission(8);
        }
        boolean booleanExtra = getIntent().getBooleanExtra("INTENT_SOURCE_FROM_PROFILE_MENU", false);
        AtomicInteger atomicInteger = this.f144647u;
        atomicInteger.incrementAndGet();
        if ((permissionView.getPermission() & 8) != (this.f144644r & 8)) {
            atomicInteger.incrementAndGet();
            if ((8 & permissionView.permission) != 0) {
                d3Var.i3();
            } else {
                d3Var.setType(d3Var.getType() & (-8388609));
            }
            b2.h0(d3Var);
            com.tencent.mm.plugin.profile.l1.fa(getIntent(), 20, 3, str);
        }
        if ((permissionView.getPermission() & 1) != (this.f144644r & 1)) {
            atomicInteger.incrementAndGet();
            SnsPermissionNotifyEvent snsPermissionNotifyEvent = new SnsPermissionNotifyEvent();
            hw hwVar = snsPermissionNotifyEvent.f52167g;
            hwVar.getClass();
            hwVar.f213091a = false;
            hwVar.f213092b = str;
            snsPermissionNotifyEvent.e();
            if ((permissionView.permission & 1) != 0) {
                com.tencent.mm.plugin.profile.l1.fa(getIntent(), booleanExtra ? 12 : 21, 3, str);
                b2.o0(d3Var);
            } else {
                b2.w0(d3Var);
                com.tencent.mm.plugin.profile.l1.fa(getIntent(), booleanExtra ? 12 : 21, 2, str);
            }
        }
        if ((permissionView.getPermission() & 2) != (this.f144644r & 2)) {
            atomicInteger.incrementAndGet();
            SnsPermissionNotifyEvent snsPermissionNotifyEvent2 = new SnsPermissionNotifyEvent();
            hw hwVar2 = snsPermissionNotifyEvent2.f52167g;
            hwVar2.getClass();
            hwVar2.f213091a = true;
            hwVar2.f213092b = str;
            boolean z16 = !((permissionView.permission & 2) != 0);
            hwVar2.f213093c = z16;
            int i16 = z16 ? 2 : 1;
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            PostSnsTagMemberOptionEvent postSnsTagMemberOptionEvent = new PostSnsTagMemberOptionEvent();
            qo qoVar = postSnsTagMemberOptionEvent.f51969g;
            qoVar.f213939e = linkedList;
            qoVar.f213935a = i16;
            qoVar.f213936b = 5L;
            qoVar.f213937c = this.f144646t;
            postSnsTagMemberOptionEvent.e();
            snsPermissionNotifyEvent2.e();
            com.tencent.mm.plugin.profile.l1.fa(getIntent(), booleanExtra ? 13 : 22, z16 ? 2 : 3, str);
        }
        if (atomicInteger.decrementAndGet() == 0) {
            return true;
        }
        this.f144645s = tw4.e1.P(this, getString(R.string.f46545yv), getString(R.string.f46927bd4), true, true, null);
        return false;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public long R6() {
        return 1L;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public int S6() {
        if (this.f144630m == null || !d3.d4(this.f144631n)) {
            return R.string.o0j;
        }
        d3 d3Var = this.f144630m;
        return kotlin.jvm.internal.o.b("3552365301", d3Var != null ? d3Var.V0() : null) ? R.string.jdf : R.string.o0j;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        rg0.j1.n().f345592b.q(291, this, this);
        rg0.j1.n().f345592b.q(com.tencent.mm.plugin.appbrand.jsapi.pay.x.CTRL_INDEX, this, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 scene) {
        Integer num;
        Integer num2;
        kotlin.jvm.internal.o.g(scene, "scene");
        d3 d3Var = this.f144630m;
        if (d3Var == null) {
            return;
        }
        m2.j("MicroMsg.SnsPermissionUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + ' ' + scene.getType(), null);
        if (scene.getType() == 291) {
            r44.f0.f341985a.Q(this.f144631n);
        }
        if (scene.getType() == 681) {
            lv0.j jVar = (lv0.j) scene;
            List list = jVar.f300839f;
            lv0.i iVar = jVar.f300838e.f300834b;
            kotlin.jvm.internal.o.e(iVar, "null cannot be cast to non-null type com.tencent.mm.modeloplog.NetSceneOplog.Resp");
            nq4 nq4Var = iVar.f300836a;
            ArrayList arrayList = (ArrayList) list;
            int size = arrayList.size();
            int i18 = 0;
            while (true) {
                if (i18 >= size) {
                    break;
                }
                if (((s53.i0) arrayList.get(i18)).b() == 72) {
                    oq4 oq4Var = nq4Var.f405927e;
                    if (oq4Var == null || (num2 = (Integer) oq4Var.f406740e.get(i18)) == null || num2.intValue() != -3400) {
                        oq4 oq4Var2 = nq4Var.f405927e;
                        if (oq4Var2 != null && (num = (Integer) oq4Var2.f406740e.get(i18)) != null && num.intValue() == 0 && !d3Var.B2()) {
                            rg0.j1.u().d().x(y2.USERINFO_EXCEED_FRIEND_LIMIT_FLAG_INT_SYNC, 0);
                        }
                    } else {
                        rg0.j1.u().d().x(y2.USERINFO_EXCEED_FRIEND_LIMIT_FLAG_INT_SYNC, 1);
                        d3Var.i3();
                        b2.h0(d3Var);
                        String str2 = ((lq4) nq4Var.f405927e.f406741f.get(i18)).f404323d;
                        if (x8.K0(str2)) {
                            View viewFindViewById = findViewById(R.id.nxr);
                            kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
                            ((TextView) viewFindViewById).getText().toString();
                        } else {
                            View viewFindViewById2 = findViewById(R.id.nxr);
                            kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
                            ((TextView) viewFindViewById2).setText(str2);
                        }
                        r1 r1Var = new r1(this);
                        r1Var.g(((lq4) nq4Var.f405927e.f406741f.get(i18)).f404323d);
                        r1Var.a(true);
                        r1Var.j(getString(R.string.hmr));
                        r1Var.m(R.string.hms);
                        r1Var.b(new p0(this));
                        r1Var.o();
                    }
                }
                i18++;
            }
            r44.f0.f341985a.Q(this.f144631n);
        }
        if (this.f144647u.decrementAndGet() == 0) {
            r3 r3Var = this.f144645s;
            if (r3Var != null) {
                if (r3Var != null) {
                    r3Var.dismiss();
                }
                this.f144645s = null;
            }
            finish();
        }
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(sf3.k.class);
    }
}
