package com.tencent.mm.plugin.vlog.model;

import android.graphics.BitmapFactory;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.plugin.recordvideo.util.MultiMediaVideoChecker;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class a1 {
    public a1(kotlin.jvm.internal.i iVar) {
    }

    public final List a(List paths, List types, List sourceFrom) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ExifInterface exifInterface;
        int i16;
        kotlin.jvm.internal.o.g(paths, "paths");
        kotlin.jvm.internal.o.g(types, "types");
        kotlin.jvm.internal.o.g(sourceFrom, "sourceFrom");
        LinkedList linkedList = new LinkedList();
        int i17 = 0;
        for (Object obj : paths) {
            int i18 = i17 + 1;
            q1Var = null;
            q1 q1Var = null;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            String path = (String) obj;
            Integer num = (Integer) ph5.n0.Y(types, i17);
            if (num != null && num.intValue() == 2) {
                kotlin.jvm.internal.o.g(path, "path");
                try {
                    e80.x0 x0VarB = MultiMediaVideoChecker.f147146a.b(path);
                    if (x0VarB != null) {
                        int i19 = x0VarB.f219710a;
                        int i26 = x0VarB.f219711b;
                        long j16 = x0VarB.f219713d;
                        int i27 = x0VarB.f219715f;
                        if (i27 == 90 || i27 == 270) {
                            i16 = i26;
                        } else {
                            i16 = i19;
                            i19 = i26;
                        }
                        q1Var = new q1(i16, i19, path, j16);
                    }
                } catch (Exception e16) {
                    int i28 = uk.b.f373543a;
                    m2.n("MicroMsg.SourceMaterial", e16, "createVideoSource error", new Object[0]);
                }
                if (q1Var != null) {
                    q1Var.f165499c = ((Number) sourceFrom.get(i17)).intValue();
                    linkedList.add(q1Var);
                }
            } else {
                kotlin.jvm.internal.o.g(path, "path");
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                com.tencent.mm.graphics.e.d(path, options);
                InputStream inputStreamF = w6.F(path);
                if (inputStreamF != null) {
                    try {
                        exifInterface = new ExifInterface(inputStreamF);
                        ai5.b.a(inputStreamF, null);
                    } finally {
                    }
                } else {
                    exifInterface = null;
                }
                Integer numValueOf = exifInterface != null ? Integer.valueOf(exifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1)) : null;
                char c16 = (numValueOf != null && numValueOf.intValue() == 6) ? 'Z' : (numValueOf != null && numValueOf.intValue() == 3) ? '\u00b4' : (numValueOf != null && numValueOf.intValue() == 8) ? '\u010e' : (char) 0;
                int i29 = options.outWidth;
                int i36 = options.outHeight;
                if (c16 == 'Z' || c16 == '\u010e') {
                    i29 = i36;
                    i36 = i29;
                }
                o0 o0Var = new o0(i29, i36, path);
                o0Var.f165499c = ((Number) sourceFrom.get(i17)).intValue();
                linkedList.add(o0Var);
            }
            i17 = i18;
        }
        return linkedList;
    }
}
