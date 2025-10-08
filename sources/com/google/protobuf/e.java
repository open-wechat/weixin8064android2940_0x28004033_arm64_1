package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes14.dex */
public abstract class e implements n8 {
    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        addAll((Iterable) iterable, (List) collection);
    }

    public static pa newUninitializedMessageException(o8 o8Var) {
        return new pa(o8Var);
    }

    public final String a(String str) {
        String name = getClass().getName();
        StringBuilder sb6 = new StringBuilder(name.length() + 60 + String.valueOf(str).length());
        sb6.append("Reading ");
        sb6.append(name);
        sb6.append(" from a ");
        sb6.append(str);
        sb6.append(" threw an IOException (should never happen).");
        return sb6.toString();
    }

    public abstract e internalMergeFrom(f fVar);

    public boolean mergeDelimitedFrom(InputStream inputStream, t4 t4Var) throws IOException {
        int i16 = inputStream.read();
        if (i16 == -1) {
            return false;
        }
        mo17mergeFrom((InputStream) new d(inputStream, d0.y(i16, inputStream)), t4Var);
        return true;
    }

    @Override // com.google.protobuf.n8
    public abstract e mergeFrom(d0 d0Var, t4 t4Var);

    /* renamed from: mergeFrom */
    public abstract e m12mergeFrom(byte[] bArr, int i16, int i17);

    /* renamed from: mergeFrom */
    public abstract e m13mergeFrom(byte[] bArr, int i16, int i17, t4 t4Var);

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        Charset charset = w6.f27264a;
        iterable.getClass();
        if (iterable instanceof g7) {
            List listC = ((g7) iterable).c();
            g7 g7Var = (g7) list;
            int size = list.size();
            for (Object obj : listC) {
                if (obj == null) {
                    int size2 = g7Var.size() - size;
                    StringBuilder sb6 = new StringBuilder(37);
                    sb6.append("Element at index ");
                    sb6.append(size2);
                    sb6.append(" is null.");
                    String string = sb6.toString();
                    for (int size3 = g7Var.size() - 1; size3 >= size; size3--) {
                        g7Var.remove(size3);
                    }
                    throw new NullPointerException(string);
                }
                if (obj instanceof y) {
                    g7Var.i((y) obj);
                } else {
                    g7Var.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof f9) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
        }
        int size4 = list.size();
        for (T t16 : iterable) {
            if (t16 == null) {
                int size5 = list.size() - size4;
                StringBuilder sb7 = new StringBuilder(37);
                sb7.append("Element at index ");
                sb7.append(size5);
                sb7.append(" is null.");
                String string2 = sb7.toString();
                int size6 = list.size();
                while (true) {
                    size6--;
                    if (size6 < size4) {
                        throw new NullPointerException(string2);
                    }
                    list.remove(size6);
                }
            } else {
                list.add(t16);
            }
        }
    }

    public boolean mergeDelimitedFrom(InputStream inputStream) {
        return mergeDelimitedFrom(inputStream, t4.a());
    }

    @Override // 
    /* renamed from: mergeFrom */
    public e mo14mergeFrom(d0 d0Var) {
        return mergeFrom(d0Var, t4.a());
    }

    public e mergeFrom(y yVar) {
        try {
            d0 d0VarN = yVar.n();
            mo14mergeFrom(d0VarN);
            d0VarN.a(0);
            return this;
        } catch (y6 e16) {
            throw e16;
        } catch (IOException e17) {
            throw new RuntimeException(a("ByteString"), e17);
        }
    }

    @Override // 
    /* renamed from: mergeFrom */
    public e mo15mergeFrom(y yVar, t4 t4Var) throws y6 {
        try {
            d0 d0VarN = yVar.n();
            mergeFrom(d0VarN, t4Var);
            d0VarN.a(0);
            return this;
        } catch (y6 e16) {
            throw e16;
        } catch (IOException e17) {
            throw new RuntimeException(a("ByteString"), e17);
        }
    }

    @Override // 
    /* renamed from: mergeFrom */
    public e mo18mergeFrom(byte[] bArr) {
        return m12mergeFrom(bArr, 0, bArr.length);
    }

    @Override // 
    /* renamed from: mergeFrom */
    public e mo19mergeFrom(byte[] bArr, t4 t4Var) {
        return m13mergeFrom(bArr, 0, bArr.length, t4Var);
    }

    @Override // 
    /* renamed from: mergeFrom */
    public e mo16mergeFrom(InputStream inputStream) {
        d0 d0VarG = d0.g(inputStream);
        mo14mergeFrom(d0VarG);
        d0VarG.a(0);
        return this;
    }

    @Override // 
    /* renamed from: mergeFrom */
    public e mo17mergeFrom(InputStream inputStream, t4 t4Var) {
        d0 d0VarG = d0.g(inputStream);
        mergeFrom(d0VarG, t4Var);
        d0VarG.a(0);
        return this;
    }

    @Override // com.google.protobuf.n8
    public e mergeFrom(o8 o8Var) {
        if (getDefaultInstanceForType().getClass().isInstance(o8Var)) {
            return internalMergeFrom((f) o8Var);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
