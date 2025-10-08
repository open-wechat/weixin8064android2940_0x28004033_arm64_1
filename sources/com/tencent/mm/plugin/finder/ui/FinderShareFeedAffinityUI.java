package com.tencent.mm.plugin.finder.ui;

import android.app.ActivityManager;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderShareFeedAffinityUI;", "Lcom/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderShareFeedAffinityUI extends FinderShareFeedRelUI {

    /* renamed from: d2, reason: collision with root package name */
    public static long f121107d2 = -1;

    /* renamed from: e2, reason: collision with root package name */
    public static FinderItem f121108e2;

    /* renamed from: b2, reason: collision with root package name */
    public boolean f121109b2;

    /* renamed from: c2, reason: collision with root package name */
    public long f121110c2 = -1;

    public final boolean H7(FinderObject finderObject, String str) {
        int i16;
        if ((nt0.w1.k() & 34359738368L) != 0) {
            return false;
        }
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119069ia).getValue()).p()).intValue();
        if (iIntValue == -1) {
            i16 = 3;
        } else {
            i16 = (iIntValue == -2 ? 1800 : iIntValue * 60 * 60) * 1000;
        }
        String str2 = "checkJump3tab onStopTime " + this.f121110c2 + " intervals " + i16 + " source " + str;
        String str3 = this.f121137z;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        if (this.f121110c2 == -1 || i16 == 0 || nt0.kc.c() - this.f121110c2 <= i16) {
            return false;
        }
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (finderObject != null) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "jump finder " + finderObject.getId(), null);
            d05.u uVar = d05.u.f207372a;
            to2.g0 g0VarA3 = ((to2.l0) uVar.e(dz0.w6.class).a(to2.l0.class)).A3(4);
            to2.i0 i0Var = to2.i0.f366252e;
            g0VarA3.a(i0Var);
            g0VarA3.f366226i = System.currentTimeMillis();
            ((to2.l0) uVar.e(dz0.w6.class).a(to2.l0.class)).A3(4).a(i0Var);
            Intent intent = new Intent();
            intent.putExtra("KEY_FINDER_JUMP_HOT_TAB", true);
            intent.putExtra("KEY_FROM_SHARE_REL", true);
            intent.putExtra("KEY_TARGET_TAB_TYPE", 4);
            intent.putExtra("KEY_OBJECT_ID", finderObject.getId());
            intent.putExtra("KEY_OBJECT_NONCE_ID", finderObject.getObjectNonceId());
            intent.putExtra("insert_source_feed", true);
            fk2.p1.f230543a.d();
            cl2.k.f24702a.n(FinderItem.Companion.a(finderObject, 0), cl2.j.f24700l);
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.na.s1((dz0.na) mVarC, context, intent, 1, false, 8, null);
        }
        this.f121110c2 = -1L;
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        boolean z16 = ((com.tencent.mm.plugin.finder.viewmodel.component.pg) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class)).f127392d;
        if (!this.f121109b2 || z16) {
            super.finish();
        } else {
            Intent intent = new Intent();
            intent.addFlags(268435456);
            oq4.l.u(this, ".ui.LauncherUI", intent, null);
            overridePendingTransition(R.anim.f34727e4, R.anim.f34736ed);
            ah0.v.T(0L, new yg(this));
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f121137z, "finishAffinity isFromMultitask " + this.f121109b2 + " isFromFloatBall " + z16, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI, com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI, com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI, com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        byte[] byteArray;
        FinderItem finderItem;
        this.f121110c2 = bundle != null ? bundle.getLong("key_get_relative_restore_stop_time", -1L) : -1L;
        Long lValueOf = bundle != null ? Long.valueOf(bundle.getLong("feed_object_id", -1L)) : null;
        if (!(lValueOf == null || lValueOf.longValue() != -1)) {
            lValueOf = null;
        }
        long longExtra = getIntent().getLongExtra("key_get_relative_open_time", -1L);
        if (longExtra != f121107d2 || (finderItem = f121108e2) == null) {
            if (lValueOf != null) {
                long jLongValue = lValueOf.longValue();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareFeedAffinityUI", "restore saveInstance " + jLongValue, null);
                getIntent().putExtra("feed_object_id", jLongValue);
                getIntent().putExtra("feed_encrypted_object_id", bundle != null ? bundle.getString("feed_encrypted_object_id") : null);
            }
        } else if (finderItem != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareFeedAffinityUI", "restore lastOpen " + longExtra, null);
            getIntent().putExtra("feed_object_id", finderItem.getId());
            getIntent().putExtra("feed_encrypted_object_id", finderItem.getEncryptedObjectId());
        }
        super.onCreate(bundle);
        f121107d2 = getIntent().getLongExtra("key_get_relative_open_time", f121107d2);
        f121108e2 = null;
        setTaskDescription(new ActivityManager.TaskDescription(getContext().getString(R.string.cfj), fv4.a.a(getContext().getResources(), R.raw.icons_filled_finder, 3.0f), 0));
        if (bundle != null && (byteArray = bundle.getByteArray("key_get_relative_restore_last_buff")) != null) {
            u7().setLastBuffer(new com.tencent.mm.protobuf.g(byteArray, 0, byteArray.length));
        }
        if (lValueOf != null) {
            FinderItem finderItemH = cl2.k.f24702a.h(lValueOf.longValue());
            if (H7(finderItemH != null ? finderItemH.getFeedObject() : null, "onCreate")) {
                return;
            }
        }
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.plugin.finder.viewmodel.component.o1 o1Var = (com.tencent.mm.plugin.finder.viewmodel.component.o1) d05.z.f207384a.a(context).e(com.tencent.mm.plugin.finder.viewmodel.component.o1.class);
        if (o1Var == null) {
            return;
        }
        o1Var.f127242e = false;
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI, com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        FinderItem finderItem = this.W1;
        H7(finderItem != null ? finderItem.getFeedObject() : null, "onResume");
        this.f121110c2 = 0L;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.o.g(outState, "outState");
        super.onSaveInstanceState(outState);
        com.tencent.mm.protobuf.g lastBuffer = u7().getLastBuffer();
        outState.putByteArray("key_get_relative_restore_last_buff", lastBuffer != null ? lastBuffer.g() : null);
        outState.putLong("key_get_relative_restore_stop_time", this.f121110c2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareFeedAffinityUI", "onSaveInstanceState", null);
        FinderItem finderItem = this.W1;
        if (finderItem != null) {
            outState.putLong("feed_object_id", finderItem.getId());
            outState.putString("feed_encrypted_object_id", finderItem.getFeedObject().getObjectNonceId());
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareFeedAffinityUI", "store onStopTime " + this.f121110c2 + " lastCenterFeed id " + ah0.v.t(finderItem.getId()) + " nonceId " + finderItem.getFeedObject().getObjectNonceId() + " pos " + this.X1, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.f121110c2 = nt0.kc.c();
        com.tencent.mm.sdk.platformtools.m2.j(this.f121137z, "onStop save onStopTime " + this.f121110c2, null);
        if (f121107d2 == getIntent().getLongExtra("key_get_relative_open_time", -1L)) {
            f121108e2 = this.W1;
        }
    }
}
