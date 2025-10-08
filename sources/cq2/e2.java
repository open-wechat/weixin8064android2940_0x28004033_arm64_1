package cq2;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdAuthUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class e2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f205296d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f205297e;

    public e2(j2 j2Var, Activity activity, Bundle bundle) {
        this.f205296d = activity;
        this.f205297e = bundle;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent(this.f205296d, (Class<?>) WalletFaceIdAuthUI.class);
        intent.putExtra("pwd", this.f205297e.getString("key_pwd1"));
        intent.putExtra("key_scene", 1);
        Activity activity = this.f205296d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/fingerprint/mgr/WalletSoterServiceImpl$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/fingerprint/mgr/WalletSoterServiceImpl$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
