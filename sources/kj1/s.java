package kj1;

import java.util.Comparator;
import wq4.bz6;

/* loaded from: classes2.dex */
public class s implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        bz6 bz6Var = (bz6) obj;
        bz6 bz6Var2 = (bz6) obj2;
        try {
            int i16 = bz6Var2.f396011e - bz6Var.f396011e;
            return i16 == 0 ? bz6Var2.f396010d.length() - bz6Var.f396010d.length() : i16;
        } catch (Exception unused) {
            return 0;
        }
    }
}
