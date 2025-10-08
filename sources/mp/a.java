package mp;

import com.tencent.mm.smiley.z0;
import java.util.LinkedList;
import java.util.Locale;
import kotlin.jvm.internal.o;
import mv0.f;
import ph5.n0;

/* loaded from: classes10.dex */
public final class a implements z0 {

    /* renamed from: a, reason: collision with root package name */
    public final mv0.e f306088a;

    /* renamed from: b, reason: collision with root package name */
    public final f f306089b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f306090c;

    public a(mv0.e eggInfo, int i16, f keyword) {
        o.g(eggInfo, "eggInfo");
        o.g(keyword, "keyword");
        this.f306088a = eggInfo;
        this.f306089b = keyword;
        String keyWord = keyword.f307221d;
        o.f(keyWord, "keyWord");
        Locale locale = Locale.getDefault();
        o.f(locale, "getDefault(...)");
        String lowerCase = keyWord.toLowerCase(locale);
        o.f(lowerCase, "toLowerCase(...)");
        int length = lowerCase.length();
        LinkedList linkedList = new LinkedList();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = lowerCase.codePointAt(iCharCount);
            linkedList.add(Integer.valueOf(iCodePointAt));
            iCharCount += Character.charCount(iCodePointAt);
        }
        this.f306090c = n0.P0(linkedList);
    }

    @Override // com.tencent.mm.smiley.z0
    public int[] a() {
        return this.f306090c;
    }
}
