package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.search.data.SearchHotWordListParcelable;
import java.util.List;
import wq4.vl2;

/* loaded from: classes2.dex */
public final class y5 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ FinderHotSearchUI f104911d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(FinderHotSearchUI finderHotSearchUI) {
        super(3);
        this.f104911d = finderHotSearchUI;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        vl2 hotWord = (vl2) obj;
        int iIntValue = ((Number) obj2).intValue();
        List list = (List) obj3;
        kotlin.jvm.internal.o.g(hotWord, "hotWord");
        int i16 = FinderHotSearchUI.f103491s;
        FinderHotSearchUI finderHotSearchUI = this.f104911d;
        finderHotSearchUI.getClass();
        Intent intent = new Intent();
        String string = hotWord.getString(0);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            if (string == null) {
                string = "";
            }
            intent.putExtra("key_search_query", string);
            com.tencent.mm.protobuf.g byteString = hotWord.getByteString(4);
            intent.putExtra("key_search_session_buffer", byteString != null ? byteString.g() : null);
            intent.putExtra("key_search_hot_word_info", SearchHotWordListParcelable.CREATOR.a(hotWord, iIntValue, list));
        }
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        AppCompatActivity context = finderHotSearchUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.Jb(context, null, intent);
        return oh5.f0.f319900a;
    }
}
