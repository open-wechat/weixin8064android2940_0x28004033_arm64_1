package com.tencent.mm.vfs;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes10.dex */
public class w4 extends o8 {

    /* renamed from: f */
    public final Key f199913f;

    /* renamed from: g */
    public final /* synthetic */ RC4EncryptedFileSystem f199914g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(RC4EncryptedFileSystem rC4EncryptedFileSystem, q2 q2Var, Key key) {
        super(q2Var);
        this.f199914g = rC4EncryptedFileSystem;
        this.f199913f = key;
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.a
    public long D(String str, q2 q2Var, String str2, boolean z16) {
        if (q2Var instanceof w4) {
            w4 w4Var = (w4) q2Var;
            RC4EncryptedFileSystem rC4EncryptedFileSystem = w4Var.f199914g;
            v2 v2Var = rC4EncryptedFileSystem.f199433f;
            RC4EncryptedFileSystem rC4EncryptedFileSystem2 = this.f199914g;
            if (v2Var == rC4EncryptedFileSystem2.f199433f && rC4EncryptedFileSystem.f199434g.equals(rC4EncryptedFileSystem2.f199434g) && w4Var.f199913f.equals(this.f199913f)) {
                q2 q2Var2 = this.f199804e;
                if (q2Var2 instanceof a) {
                    return ((a) q2Var2).D(str, w4Var.f199804e, str2, z16);
                }
            }
        }
        return super.D(str, q2Var, str2, z16);
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.a
    public boolean E(String str, q2 q2Var, String str2) {
        if (q2Var instanceof w4) {
            w4 w4Var = (w4) q2Var;
            RC4EncryptedFileSystem rC4EncryptedFileSystem = w4Var.f199914g;
            v2 v2Var = rC4EncryptedFileSystem.f199433f;
            RC4EncryptedFileSystem rC4EncryptedFileSystem2 = this.f199914g;
            if (v2Var == rC4EncryptedFileSystem2.f199433f && rC4EncryptedFileSystem.f199434g.equals(rC4EncryptedFileSystem2.f199434g) && w4Var.f199913f.equals(this.f199913f)) {
                q2 q2Var2 = this.f199804e;
                if (q2Var2 instanceof a) {
                    return ((a) q2Var2).E(str, w4Var.f199804e, str2);
                }
            }
        }
        return super.E(str, q2Var, str2);
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public InputStream a(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, FileNotFoundException {
        Key key = this.f199913f;
        if (key == null) {
            throw new FileNotFoundException("Key is not initialized.");
        }
        try {
            Cipher cipher = Cipher.getInstance("RC4");
            cipher.init(2, key);
            return new CipherInputStream(this.f199804e.a(str), cipher);
        } catch (GeneralSecurityException e16) {
            throw ((FileNotFoundException) new FileNotFoundException("Failed to initialize cipher: " + e16.getMessage()).initCause(e16));
        }
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public OutputStream c(String str, boolean z16) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, FileNotFoundException {
        Key key = this.f199913f;
        if (key == null) {
            throw new FileNotFoundException("Key is not initialized.");
        }
        if (z16) {
            throw new FileNotFoundException("Appending encrypted files is not supported.");
        }
        try {
            Cipher cipher = Cipher.getInstance("RC4");
            cipher.init(1, key);
            return new CipherOutputStream(this.f199804e.c(str, false), cipher);
        } catch (GeneralSecurityException e16) {
            throw ((FileNotFoundException) new FileNotFoundException("Failed to initialize cipher: " + e16.getMessage()).initCause(e16));
        }
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public int p() {
        return this.f199804e.p() & (-19);
    }

    @Override // com.tencent.mm.vfs.a
    public String toString() {
        return "rc4 <- " + this.f199804e;
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199914g;
    }
}
