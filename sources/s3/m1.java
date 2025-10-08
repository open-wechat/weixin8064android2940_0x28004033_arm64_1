package s3;

import android.os.PersistableBundle;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes11.dex */
public abstract class m1 {
    public static p1 a(PersistableBundle persistableBundle) {
        o1 o1Var = new o1();
        o1Var.f351636a = persistableBundle.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        o1Var.f351638c = persistableBundle.getString("uri");
        o1Var.f351639d = persistableBundle.getString("key");
        o1Var.f351640e = persistableBundle.getBoolean("isBot");
        o1Var.f351641f = persistableBundle.getBoolean("isImportant");
        return new p1(o1Var);
    }

    public static PersistableBundle b(p1 p1Var) {
        PersistableBundle persistableBundle = new PersistableBundle();
        CharSequence charSequence = p1Var.f351642a;
        persistableBundle.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, charSequence != null ? charSequence.toString() : null);
        persistableBundle.putString("uri", p1Var.f351644c);
        persistableBundle.putString("key", p1Var.f351645d);
        persistableBundle.putBoolean("isBot", p1Var.f351646e);
        persistableBundle.putBoolean("isImportant", p1Var.f351647f);
        return persistableBundle;
    }
}
