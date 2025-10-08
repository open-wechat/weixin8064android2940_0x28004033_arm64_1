package ja;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.search.verification.client.SearchActionVerificationClientService;
import ia.b;
import ia.c;

/* loaded from: classes8.dex */
public class a implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SearchActionVerificationClientService f278763d;

    public a(SearchActionVerificationClientService searchActionVerificationClientService) {
        this.f278763d = searchActionVerificationClientService;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        c aVar;
        SearchActionVerificationClientService searchActionVerificationClientService = this.f278763d;
        boolean z16 = searchActionVerificationClientService.f26267d;
        int i16 = b.f268600d;
        if (iBinder == null) {
            aVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.search.verification.api.ISearchActionVerificationService");
            aVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof c)) ? new ia.a(iBinder) : (c) iInterfaceQueryLocalInterface;
        }
        searchActionVerificationClientService.f26271h = aVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        SearchActionVerificationClientService searchActionVerificationClientService = this.f278763d;
        searchActionVerificationClientService.f26271h = null;
        boolean z16 = searchActionVerificationClientService.f26267d;
    }
}
