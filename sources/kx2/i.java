package kx2;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class i {

    /* renamed from: a */
    public final Context f294483a;

    /* renamed from: b */
    public b7.c f294484b;

    /* renamed from: c */
    public ServiceConnection f294485c;

    /* renamed from: d */
    public boolean f294486d = false;

    /* renamed from: e */
    public int f294487e;

    /* renamed from: f */
    public h f294488f;

    public i(Context context) {
        this.f294483a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0013 A[Catch: RemoteException -> 0x004b, TryCatch #0 {RemoteException -> 0x004b, blocks: (B:21:0x000b, B:24:0x0027, B:27:0x0039, B:28:0x004a, B:23:0x0013), top: B:32:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(kx2.i r3, java.lang.String r4) throws kx2.a {
        /*
            java.lang.String r0 = "Error consuming token "
            java.lang.String r1 = "Can't consume "
            java.lang.String r2 = "consume"
            r3.c(r2)
            if (r4 == 0) goto L13
            java.lang.String r2 = ""
            boolean r2 = r4.equals(r2)     // Catch: android.os.RemoteException -> L4b
            if (r2 == 0) goto L27
        L13:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: android.os.RemoteException -> L4b
            r2.<init>(r1)     // Catch: android.os.RemoteException -> L4b
            r2.append(r4)     // Catch: android.os.RemoteException -> L4b
            java.lang.String r1 = ". No token."
            r2.append(r1)     // Catch: android.os.RemoteException -> L4b
            java.lang.String r1 = r2.toString()     // Catch: android.os.RemoteException -> L4b
            r3.g(r1)     // Catch: android.os.RemoteException -> L4b
        L27:
            b7.c r1 = r3.f294484b     // Catch: android.os.RemoteException -> L4b
            android.content.Context r3 = r3.f294483a     // Catch: android.os.RemoteException -> L4b
            java.lang.String r3 = r3.getPackageName()     // Catch: android.os.RemoteException -> L4b
            b7.a r1 = (b7.a) r1     // Catch: android.os.RemoteException -> L4b
            r2 = 3
            int r3 = r1.c(r2, r3, r4)     // Catch: android.os.RemoteException -> L4b
            if (r3 != 0) goto L39
            return
        L39:
            kx2.a r1 = new kx2.a     // Catch: android.os.RemoteException -> L4b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: android.os.RemoteException -> L4b
            r2.<init>(r0)     // Catch: android.os.RemoteException -> L4b
            r2.append(r4)     // Catch: android.os.RemoteException -> L4b
            java.lang.String r0 = r2.toString()     // Catch: android.os.RemoteException -> L4b
            r1.<init>(r3, r0)     // Catch: android.os.RemoteException -> L4b
            throw r1     // Catch: android.os.RemoteException -> L4b
        L4b:
            r3 = move-exception
            kx2.a r0 = new kx2.a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Remote exception while consuming. token: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r1 = -1001(0xfffffffffffffc17, float:NaN)
            r0.<init>(r1, r4, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kx2.i.a(kx2.i, java.lang.String):void");
    }

    public static int b(i iVar, Intent intent, String str) {
        Context context = iVar.f294483a;
        context.getPackageName();
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<String> arrayList3 = new ArrayList<>();
        String string = null;
        do {
            b7.c cVar = iVar.f294484b;
            String packageName = context.getPackageName();
            b7.a aVar = (b7.a) cVar;
            aVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.android.vending.billing.IInAppBillingService");
                parcelObtain.writeInt(3);
                parcelObtain.writeString(packageName);
                parcelObtain.writeString(str);
                parcelObtain.writeString(string);
                aVar.f12836d.transact(4, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                Bundle bundle = (Bundle) (parcelObtain2.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcelObtain2) : null);
                parcelObtain2.recycle();
                parcelObtain.recycle();
                int iE = iVar.e(bundle);
                String.valueOf(iE);
                if (iE != 0) {
                    return iE;
                }
                if (!bundle.containsKey("INAPP_PURCHASE_ITEM_LIST") || !bundle.containsKey("INAPP_PURCHASE_DATA_LIST") || !bundle.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                    iVar.g("Bundle returned from getPurchases() doesn't contain required fields.");
                    return TXLivePluginDef.ErrorCode.CODE_PARAMTYPEERROR;
                }
                arrayList.addAll(bundle.getStringArrayList("INAPP_PURCHASE_ITEM_LIST"));
                arrayList2.addAll(bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST"));
                arrayList3.addAll(bundle.getStringArrayList("INAPP_DATA_SIGNATURE_LIST"));
                string = bundle.getString("INAPP_CONTINUATION_TOKEN");
            } catch (Throwable th6) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th6;
            }
        } while (!TextUtils.isEmpty(string));
        intent.putStringArrayListExtra("INAPP_PURCHASE_ITEM_LIST", arrayList);
        intent.putStringArrayListExtra("INAPP_PURCHASE_DATA_LIST", arrayList2);
        intent.putStringArrayListExtra("INAPP_DATA_SIGNATURE_LIST", arrayList3);
        return 0;
    }

    public static String f(int i16) {
        String[] strArrSplit = "0:OK/1:User Canceled/2:Unknown/3:Billing Unavailable/4:Item unavailable/5:Developer Error/6:Error/7:Item Already Owned/8:Item not owned".split("/");
        String[] strArrSplit2 = "0:OK/-1001:Remote exception during initialization/-1002:Bad response received/-1003:Purchase signature verification failed/-1004:Send intent failed/-1005:User cancelled/-1006:Unknown purchase response/-1007:Missing token/-1008:Unknown error/-1009:Subscriptions not available/-1010:Invalid consumption attempt".split("/");
        if (i16 > -1000) {
            if (i16 >= 0 && i16 < strArrSplit.length) {
                return strArrSplit[i16];
            }
            return String.valueOf(i16) + ":Unknown";
        }
        int i17 = (-1000) - i16;
        if (i17 >= 0 && i17 < strArrSplit2.length) {
            return strArrSplit2[i17];
        }
        return String.valueOf(i16) + ":Unknown IAB Helper Error";
    }

    public final void c(String str) {
        if (this.f294486d) {
            return;
        }
        m2.e("MicroMsg.IabHelper", "Illegal state for operation (" + str + "): IAB helper is not set up.", null);
        throw new IllegalStateException("IAB helper is not set up. Can't perform operation: " + str);
    }

    public void d() {
        this.f294486d = false;
        ServiceConnection serviceConnection = this.f294485c;
        if (serviceConnection != null) {
            try {
                Context context = this.f294483a;
                if (context != null) {
                    context.unbindService(serviceConnection);
                }
            } catch (IllegalArgumentException e16) {
                m2.e("MicroMsg.IabHelper", e16.toString(), null);
            }
            this.f294485c = null;
            this.f294484b = null;
        }
    }

    public final int e(Bundle bundle) {
        Object obj = bundle.get("RESPONSE_CODE");
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof Long) {
            return (int) ((Long) obj).longValue();
        }
        g("Unexpected type for bundle response code.");
        g(obj.getClass().getName());
        throw new RuntimeException("Unexpected type for bundle response code: ".concat(obj.getClass().getName()));
    }

    public final void g(String str) {
        m2.e("MicroMsg.IabHelper", "In-app billing error: " + str, null);
    }

    public void h(g gVar) {
        if (this.f294486d) {
            throw new IllegalStateException("IAB helper is already set up.");
        }
        this.f294485c = new b(this, gVar);
        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
        intent.setPackage("com.android.vending");
        Context context = this.f294483a;
        if (context != null && context.getPackageManager() != null && context.getPackageManager().queryIntentServices(intent, 0) != null && !context.getPackageManager().queryIntentServices(intent, 0).isEmpty()) {
            context.bindService(intent, this.f294485c, 1);
        } else if (gVar != null) {
            gVar.a(new j(-2001, "Google play not installed!"));
        }
    }
}
