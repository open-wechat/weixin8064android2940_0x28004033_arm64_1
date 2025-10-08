package hr4;

import android.content.SharedPreferences;

/* loaded from: classes11.dex */
public class p extends o {
    public p(String str, boolean z16) {
        super(str, Boolean.valueOf(z16));
    }

    @Override // hr4.o
    public void a(SharedPreferences.Editor editor) {
        editor.putBoolean(this.f264605a, ((Boolean) this.f264606b).booleanValue());
    }

    @Override // hr4.n
    public String getDescription() {
        return "putBoolean(" + this.f264605a + ", " + this.f264606b + ")";
    }
}
