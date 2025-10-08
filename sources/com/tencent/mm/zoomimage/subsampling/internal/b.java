package com.tencent.mm.zoomimage.subsampling.internal;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f201541d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar) {
        super(0);
        this.f201541d = dVar;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        va5.f fVar = this.f201541d.f201552e;
        kotlin.jvm.internal.o.g(fVar, "<this>");
        z7 z7VarA = z7.a(((va5.b) fVar).f380699a);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        InputStream inputStreamE = w6.E(z7VarA, a3.f199467a.o(z7VarA, null));
        try {
            int attributeInt = new ExifInterface(inputStreamE).getAttributeInt(ExifInterface.TAG_ORIENTATION, 0);
            ai5.b.a(inputStreamE, null);
            return new e(attributeInt);
        } finally {
        }
    }
}
