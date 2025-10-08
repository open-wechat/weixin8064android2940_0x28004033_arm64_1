package sa;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.util.Log;
import com.google.firebase.iid.zzi;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public final class n extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f354170a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(m mVar, Looper looper) {
        super(looper);
        this.f354170a = mVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        String strGroup;
        Bundle extras;
        String str;
        m mVar = this.f354170a;
        mVar.getClass();
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new z());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof zzi) {
                        mVar.f354168f = (zzi) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        mVar.f354167e = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (!"com.google.android.c2dm.intent.REGISTRATION".equals(action)) {
                    if (Log.isLoggable("FirebaseInstanceId", 3)) {
                        String strValueOf = String.valueOf(action);
                        if (strValueOf.length() != 0) {
                            "Unexpected response action: ".concat(strValueOf);
                            return;
                        }
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra != null) {
                    Matcher matcher = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)").matcher(stringExtra);
                    if (matcher.matches()) {
                        strGroup = matcher.group(1);
                        String strGroup2 = matcher.group(2);
                        extras = intent2.getExtras();
                        extras.putString("registration_id", strGroup2);
                        mVar.a(strGroup, extras);
                    }
                    if (Log.isLoggable("FirebaseInstanceId", 3)) {
                        str = "Unexpected response string: ";
                        if (stringExtra.length() == 0) {
                            return;
                        }
                        str.concat(stringExtra);
                        return;
                    }
                    return;
                }
                stringExtra = intent2.getStringExtra("error");
                if (stringExtra == null) {
                    new StringBuilder(String.valueOf(intent2.getExtras()).length() + 49);
                    return;
                }
                if (Log.isLoggable("FirebaseInstanceId", 3) && stringExtra.length() != 0) {
                    "Received InstanceID error ".concat(stringExtra);
                }
                if (!stringExtra.startsWith("|")) {
                    synchronized (mVar.f354163a) {
                        int i16 = 0;
                        while (true) {
                            t0.n nVar = mVar.f354163a;
                            if (i16 < nVar.f360074f) {
                                mVar.a((String) nVar.h(i16), intent2.getExtras());
                                i16++;
                            }
                        }
                    }
                    return;
                }
                String[] strArrSplit = stringExtra.split("\\|");
                if (strArrSplit.length <= 2 || !"ID".equals(strArrSplit[1])) {
                    str = "Unexpected structured response ";
                    if (stringExtra.length() == 0) {
                        return;
                    }
                    str.concat(stringExtra);
                    return;
                }
                strGroup = strArrSplit[2];
                String strSubstring = strArrSplit[3];
                if (strSubstring.startsWith(":")) {
                    strSubstring = strSubstring.substring(1);
                }
                extras = intent2.putExtra("error", strSubstring).getExtras();
                mVar.a(strGroup, extras);
            }
        }
    }
}
