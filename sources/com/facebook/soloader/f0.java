package com.facebook.soloader;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Objects;

/* loaded from: classes11.dex */
public class f0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ File f25653d;

    /* renamed from: e */
    public final /* synthetic */ byte[] f25654e;

    /* renamed from: f */
    public final /* synthetic */ h0 f25655f;

    /* renamed from: g */
    public final /* synthetic */ File f25656g;

    /* renamed from: h */
    public final /* synthetic */ t f25657h;

    /* renamed from: i */
    public final /* synthetic */ m0 f25658i;

    public f0(m0 m0Var, File file, byte[] bArr, h0 h0Var, File file2, t tVar) {
        this.f25658i = m0Var;
        this.f25653d = file;
        this.f25654e = bArr;
        this.f25655f = h0Var;
        this.f25656g = file2;
        this.f25657h = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f25657h;
        m0 m0Var = this.f25658i;
        try {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(this.f25653d, "rw");
                try {
                    randomAccessFile.write(this.f25654e);
                    randomAccessFile.setLength(randomAccessFile.getFilePointer());
                    randomAccessFile.close();
                    randomAccessFile = new RandomAccessFile(new File(m0Var.f25651a, "dso_manifest"), "rw");
                    try {
                        h0 h0Var = this.f25655f;
                        h0Var.getClass();
                        randomAccessFile.writeByte(1);
                        g0[] g0VarArr = h0Var.f25664a;
                        randomAccessFile.writeInt(g0VarArr.length);
                        for (int i16 = 0; i16 < g0VarArr.length; i16++) {
                            randomAccessFile.writeUTF(g0VarArr[i16].f25659d);
                            randomAccessFile.writeUTF(g0VarArr[i16].f25660e);
                        }
                        randomAccessFile.close();
                        e0.b(m0Var.f25651a);
                        m0.m(this.f25656g, (byte) 1);
                    } finally {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } finally {
                Objects.toString(m0Var.f25651a);
                tVar.close();
            }
        } catch (IOException e16) {
            throw new RuntimeException(e16);
        }
    }
}
