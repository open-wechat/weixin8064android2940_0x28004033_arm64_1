package kj3;

import android.graphics.Matrix;
import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.f6;
import com.tencent.mm.feature.emoji.p1;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import wq4.bf0;
import wq4.fd;
import wq4.ne0;
import wq4.om6;

/* loaded from: classes10.dex */
public final class j extends a {

    /* renamed from: g */
    public final IEmojiInfo f290637g;

    /* renamed from: h */
    public final Matrix f290638h;

    public /* synthetic */ j(IEmojiInfo iEmojiInfo, Matrix matrix, Matrix matrix2, int i16, kotlin.jvm.internal.i iVar) {
        this(iEmojiInfo, (i16 & 2) != 0 ? new Matrix() : matrix, (i16 & 4) != 0 ? new Matrix() : matrix2);
    }

    @Override // kj3.o
    public com.tencent.mm.protobuf.f toProtoBuf() {
        String md52;
        String name;
        bf0 bf0Var = new bf0();
        String str = "";
        IEmojiInfo iEmojiInfo = this.f290637g;
        if (iEmojiInfo == null || (md52 = iEmojiInfo.getMd5()) == null) {
            md52 = "";
        }
        bf0Var.f395518d = md52;
        if (iEmojiInfo != null && (name = iEmojiInfo.getName()) != null) {
            str = name;
        }
        bf0Var.f395519e = str;
        bf0Var.f395520f = f(this.f290590f);
        bf0Var.f395521g = f(this.f290638h);
        bf0Var.f395522h = e();
        return bf0Var;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("[");
        sb6.append(hashCode());
        sb6.append("]md5:");
        IEmojiInfo iEmojiInfo = this.f290637g;
        sb6.append(iEmojiInfo != null ? iEmojiInfo.getMd5() : null);
        sb6.append(" name:");
        sb6.append(iEmojiInfo != null ? iEmojiInfo.getName() : null);
        return sb6.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(IEmojiInfo iEmojiInfo, Matrix showMatrix, Matrix editorMatrix) {
        super(e.f290624f);
        kotlin.jvm.internal.o.g(showMatrix, "showMatrix");
        kotlin.jvm.internal.o.g(editorMatrix, "editorMatrix");
        Matrix matrix = new Matrix();
        this.f290638h = matrix;
        this.f290637g = iEmojiInfo;
        matrix.set(showMatrix);
        this.f290590f.set(editorMatrix);
        String string = toString();
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.EmojiItem", string, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(fd proto) {
        super(e.f290624f);
        kotlin.jvm.internal.o.g(proto, "proto");
        this.f290638h = new Matrix();
        try {
            bf0 bf0Var = new bf0();
            byte[] bArr = proto.f398979e.f405660f.f181696a;
            if (bArr == null) {
                bf0Var = null;
            } else {
                try {
                    bf0Var.parseFrom(bArr);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            if (bf0Var != null) {
                f6 f6Var = (f6) n0.c(f6.class);
                String str = bf0Var.f395518d;
                ((p1) f6Var).getClass();
                this.f290637g = ((gz.g) ((qt1.s) n0.c(qt1.s.class))).fa().y(str);
                Matrix matrix = this.f290638h;
                om6 showMatrix = bf0Var.f395521g;
                kotlin.jvm.internal.o.f(showMatrix, "showMatrix");
                matrix.setValues(g(showMatrix));
                Matrix matrix2 = this.f290590f;
                om6 editorMatrix = bf0Var.f395520f;
                kotlin.jvm.internal.o.f(editorMatrix, "editorMatrix");
                matrix2.setValues(g(editorMatrix));
                ne0 ne0Var = bf0Var.f395522h;
                if (ne0Var != null) {
                    this.f290587c.d(ne0Var.f405607d, ne0Var.f405608e);
                }
                String string = toString();
                int i16 = uk.b.f373543a;
                m2.j("MicroMsg.EmojiItem", string, null);
            }
        } catch (IOException e17) {
            int i17 = uk.b.f373543a;
            m2.n("MicroMsg.EmojiItem", e17, "EmojiItem parse error", new Object[0]);
        }
    }
}
