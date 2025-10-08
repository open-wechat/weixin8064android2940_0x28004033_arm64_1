package hs2;

import fs2.w;
import java.util.Comparator;

/* loaded from: classes9.dex */
public class c implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final c f264700d = new c();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        w wVar = (w) obj;
        w wVar2 = (w) obj2;
        int i16 = wVar.f233143c - wVar2.f233143c;
        if (i16 != 0) {
            return i16;
        }
        int i17 = wVar.f233150j - wVar2.f233150j;
        return i17 != 0 ? i17 : wVar.f233151k.compareTo(wVar2.f233151k);
    }
}
