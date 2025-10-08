package com.tencent.mm.pluginsdk.ui.span;

/* loaded from: classes7.dex */
public class m {

    /* renamed from: d, reason: collision with root package name */
    public static final m f180794d = new m();

    /* renamed from: a, reason: collision with root package name */
    public int f180795a;

    /* renamed from: b, reason: collision with root package name */
    public int f180796b;

    /* renamed from: c, reason: collision with root package name */
    public l f180797c;

    public void a(String str) {
        if (this.f180797c == null) {
            this.f180797c = new l(this, null);
        }
        char[] charArray = str.toUpperCase().toCharArray();
        l lVar = this.f180797c;
        for (int i16 = 0; i16 < charArray.length; i16++) {
            char c16 = charArray[i16];
            this.f180795a++;
            int i17 = c16 <= '9' ? c16 - '0' : (c16 - 'A') + 10;
            if (lVar.f180793b == null) {
                lVar.f180793b = new l[36];
                this.f180796b += 36;
            }
            l[] lVarArr = lVar.f180793b;
            if (lVarArr[i17] == null) {
                lVarArr[i17] = new l(this, null);
                this.f180796b++;
            }
            lVar = lVarArr[i17];
            if (i16 == charArray.length - 1) {
                lVar.f180792a = true;
            }
        }
    }
}
