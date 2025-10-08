package vz0;

import android.accounts.Account;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SyncResult;
import android.os.Bundle;
import com.tencent.mm.plugin.account.model.ContactsSyncService;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes7.dex */
public class f extends AbstractThreadedSyncAdapter {

    /* renamed from: a */
    public final Context f387237a;

    public f(ContactsSyncService contactsSyncService, Context context) {
        super(context, true);
        this.f387237a = context;
        m2.j("MicroMsg.ContactsSyncService", "ContactsSyncService SyncAdapterImpl construction", null);
    }

    @Override // android.content.AbstractThreadedSyncAdapter
    public void onPerformSync(Account account, Bundle bundle, String str, ContentProviderClient contentProviderClient, SyncResult syncResult) {
        m2.j("MicroMsg.ContactsSyncService", "ContactsSyncService SyncAdapterImpl onPerformSync", null);
        if (j1.a()) {
            m2.s("MicroMsg.ContactsSyncService", "Don't auto sync contacts again from now on!!!", null);
        } else {
            m2.e("MicroMsg.ContactsSyncService", "ContactsSyncService account not ready, ignore this sync", null);
        }
    }
}
