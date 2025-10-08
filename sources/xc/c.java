package xc;

import android.graphics.Bitmap;
import android.graphics.Rect;

/* loaded from: classes8.dex */
public class c extends a {
    @Override // l21.a
    public boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.startsWith("http://") || lowerCase.startsWith("https://");
    }

    @Override // l21.a
    public Bitmap b(String str, Rect rect, l21.b bVar) {
        return null;
    }

    @Override // xc.a
    public void d(String str, l21.c cVar) {
    }

    @Override // l21.a
    public String key() {
        return "NetworkImageReader";
    }
}
