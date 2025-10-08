package hr4;

import android.content.SharedPreferences;

/* loaded from: classes11.dex */
public class q extends o {
    public q(String str, int i16) {
        super(str, Integer.valueOf(i16));
    }

    @Override // hr4.o
    public void a(SharedPreferences.Editor editor) {
        editor.putInt(this.f264605a, ((Integer) this.f264606b).intValue());
    }

    @Override // hr4.n
    public String getDescription() {
        return "putInt(" + this.f264605a + ", " + this.f264606b + ")";
    }
}
