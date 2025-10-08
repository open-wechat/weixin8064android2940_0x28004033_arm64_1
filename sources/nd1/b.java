package nd1;

import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class b extends f implements a {

    /* renamed from: g, reason: collision with root package name */
    public static final ByteBuffer f310094g = ByteBuffer.allocate(0);

    /* renamed from: e, reason: collision with root package name */
    public int f310095e;

    /* renamed from: f, reason: collision with root package name */
    public String f310096f;

    public b() {
        super(d.CLOSING);
        this.f310105a = true;
    }

    @Override // nd1.f, nd1.e
    public ByteBuffer a() {
        return this.f310095e == 1005 ? f310094g : this.f310107c;
    }

    @Override // nd1.f, nd1.c
    public void b(ByteBuffer byteBuffer) throws md1.c {
        this.f310107c = byteBuffer;
        this.f310095e = 1005;
        byteBuffer.mark();
        if (byteBuffer.remaining() >= 2) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.position(2);
            byteBufferAllocate.putShort(byteBuffer.getShort());
            byteBufferAllocate.position(0);
            int i16 = byteBufferAllocate.getInt();
            this.f310095e = i16;
            if (i16 == 1006 || i16 == 1015 || i16 == 1005 || i16 > 4999 || i16 < 1000 || i16 == 1004) {
                throw new md1.c("closecode must not be sent over the wire: " + this.f310095e);
            }
        }
        byteBuffer.reset();
        if (this.f310095e == 1005) {
            this.f310096f = pd1.c.a(this.f310107c);
            return;
        }
        ByteBuffer byteBuffer2 = this.f310107c;
        int iPosition = byteBuffer2.position();
        try {
            try {
                byteBuffer2.position(byteBuffer2.position() + 2);
                this.f310096f = pd1.c.a(byteBuffer2);
            } catch (IllegalArgumentException e16) {
                throw new md1.c(e16);
            }
        } finally {
            byteBuffer2.position(iPosition);
        }
    }

    @Override // nd1.f
    public String toString() {
        return super.toString() + "code: " + this.f310095e;
    }

    public b(int i16, String str) throws md1.b {
        super(d.CLOSING);
        this.f310105a = true;
        String str2 = "";
        str = str == null ? "" : str;
        if (i16 == 1015) {
            i16 = 1005;
        } else {
            str2 = str;
        }
        if (i16 == 1005) {
            if (str2.length() > 0) {
                throw new md1.b(1002, "A close frame must have a closecode if it has a reason");
            }
            return;
        }
        byte[] bArrB = pd1.c.b(str2);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(i16);
        byteBufferAllocate.position(2);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArrB.length + 2);
        byteBufferAllocate2.put(byteBufferAllocate);
        byteBufferAllocate2.put(bArrB);
        byteBufferAllocate2.rewind();
        b(byteBufferAllocate2);
    }
}
