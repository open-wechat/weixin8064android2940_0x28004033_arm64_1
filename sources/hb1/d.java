package hb1;

import android.database.Cursor;
import ht4.i0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f260422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f260423e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList f260424f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h0 h0Var, String str, LinkedList linkedList) {
        super(1);
        this.f260422d = h0Var;
        this.f260423e = str;
        this.f260424f = linkedList;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        i0 db6 = (i0) obj;
        kotlin.jvm.internal.o.g(db6, "db");
        StringBuilder sb6 = new StringBuilder("select cacheFilePath from WxaAppWebRenderingCacheAccessStatsTable where ");
        h0 h0Var = this.f260422d;
        sb6.append((String) h0Var.f292782d);
        String string = sb6.toString();
        String str = this.f260423e;
        Cursor cursorJ = db6.j(string, new String[]{str});
        LinkedList linkedList = this.f260424f;
        try {
            if (cursorJ.moveToFirst()) {
                do {
                    String string2 = cursorJ.getString(0);
                    if (!(string2 == null || string2.length() == 0)) {
                        linkedList.add(string2);
                    }
                } while (cursorJ.moveToNext());
            }
            ai5.b.a(cursorJ, null);
            db6.delete("WxaAppWebRenderingCacheAccessStatsTable", (String) h0Var.f292782d, new String[]{str});
            return f0.f319900a;
        } finally {
        }
    }
}
