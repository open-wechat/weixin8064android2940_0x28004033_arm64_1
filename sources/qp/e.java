package qp;

import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.storage.y2;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class e extends a {

    /* renamed from: a, reason: collision with root package name */
    public final String f338600a;

    /* renamed from: b, reason: collision with root package name */
    public final y2 f338601b;

    /* renamed from: c, reason: collision with root package name */
    public final List f338602c;

    /* renamed from: d, reason: collision with root package name */
    public final List f338603d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338604e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(EmojiDebugUI emojiDebugUI, String title, y2 configKey, List contentArray, List valueArray) {
        super(emojiDebugUI);
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(configKey, "configKey");
        kotlin.jvm.internal.o.g(contentArray, "contentArray");
        kotlin.jvm.internal.o.g(valueArray, "valueArray");
        this.f338604e = emojiDebugUI;
        this.f338600a = title;
        this.f338601b = configKey;
        this.f338602c = contentArray;
        this.f338603d = valueArray;
    }

    @Override // qp.a
    public void a() {
        LinkedList linkedList = new LinkedList();
        int size = this.f338602c.size();
        for (int i16 = 0; i16 < size; i16++) {
            linkedList.add(Integer.valueOf(i16));
        }
        EmojiDebugUI emojiDebugUI = this.f338604e;
        List list = this.f338602c;
        tw4.e1.c(emojiDebugUI, "", list, ph5.n0.Q0(ph5.c0.g(list)), "", new d(this.f338604e, this));
    }

    @Override // qp.a
    public String c() {
        return this.f338600a;
    }

    @Override // qp.a
    public String d() {
        List list = this.f338603d;
        Object obj = list.get(0);
        boolean z16 = EmojiDebugUI.h;
        this.f338604e.getClass();
        int iIndexOf = list.indexOf(rg0.j1.u().d().m(this.f338601b, obj));
        List list2 = this.f338602c;
        return (iIndexOf < 0 || iIndexOf >= list2.size()) ? (String) list2.get(0) : (String) list2.get(iIndexOf);
    }
}
