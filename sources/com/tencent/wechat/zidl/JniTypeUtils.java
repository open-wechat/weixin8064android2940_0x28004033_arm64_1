package com.tencent.wechat.zidl;

import au0.y;
import com.google.protobuf.h5;
import com.google.protobuf.n5;
import com.google.protobuf.y6;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes14.dex */
public class JniTypeUtils {
    public static <T extends n5> Object[] java2JniVV(T[] tArr) {
        ArrayList arrayList = new ArrayList();
        for (T t16 : tArr) {
            arrayList.add(t16.toByteArray());
        }
        return arrayList.toArray();
    }

    public static <T extends n5> ArrayList<T> jni2JavaVV(T t16, ArrayList<byte[]> arrayList) {
        y yVar = (ArrayList<T>) new ArrayList();
        Iterator<byte[]> it = arrayList.iterator();
        while (it.hasNext()) {
            byte[] next = it.next();
            h5 h5VarNewBuilderForType = t16.newBuilderForType();
            try {
                h5VarNewBuilderForType.mergeFrom(com.google.protobuf.y.g(next));
                yVar.add(h5VarNewBuilderForType.build());
            } catch (y6 unused) {
            }
        }
        return yVar;
    }
}
