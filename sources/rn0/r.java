package rn0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final List f347531a = Collections.synchronizedList(new ArrayList());

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f347532b = new HashMap();

    public static h a(int i16) {
        ma5.d dVar = (ma5.d) f347532b.get(Integer.valueOf(i16));
        if (dVar == null) {
            m2.s("MicroMsg.AppMessage", "get for type(%s) is null", Integer.valueOf(i16));
            return null;
        }
        h hVar = (h) dVar.get();
        hVar.getClass();
        return hVar;
    }
}
