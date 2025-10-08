package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.ZipInputStream;

/* loaded from: classes8.dex */
public class e3 implements g3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i3 f71765a;

    public e3(i3 i3Var) {
        this.f71765a = i3Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.g3
    public i1 a(r6 r6Var, Object... objArr) {
        if (k1.a(r6Var)) {
            return i1.ERR_SYMLINK;
        }
        InputStream inputStream = (InputStream) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        boolean z16 = inputStream instanceof ZipInputStream;
        i1 i1Var = i1.ERR_EXCEED_DIRECTORY_MAX_SIZE;
        i1 i1Var2 = i1.OK;
        i1 i1Var3 = i1.ERR_OP_FAIL;
        if (z16) {
            if (k1.j((ZipInputStream) inputStream, r6Var.o()) != 0) {
                return i1Var3;
            }
            if (this.f71765a.f71819f <= 0 || this.f71765a.c() <= this.f71765a.f71819f) {
                return i1Var2;
            }
            r6Var.l();
            return i1Var;
        }
        if (r6Var.w()) {
            return i1.RET_ALREADY_EXISTS;
        }
        if (this.f71765a.f71819f > 0) {
            try {
                if (this.f71765a.c() + inputStream.available() > this.f71765a.f71819f) {
                    return i1Var;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageNonFlattenedFileSystem", "writeFile, access available e=%s", e16);
                return i1Var3;
            }
        }
        if (!r6Var.m() && zBooleanValue) {
            return i1.RET_NOT_EXISTS;
        }
        OutputStream outputStreamL = null;
        try {
            outputStreamL = w6.L(r6Var.o(), zBooleanValue);
            byte[] bArr = new byte[4096];
            while (true) {
                int i16 = inputStream.read(bArr, 0, 4096);
                if (i16 == -1) {
                    outputStreamL.flush();
                    return i1Var2;
                }
                outputStreamL.write(bArr, 0, i16);
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageNonFlattenedFileSystem", "writeFile exp %s", e17);
            return i1Var3;
        } finally {
            x8.v1(outputStreamL);
            x8.v1(inputStream);
        }
    }
}
