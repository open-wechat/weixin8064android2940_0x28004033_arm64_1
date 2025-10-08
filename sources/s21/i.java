package s21;

/* loaded from: classes8.dex */
public class i implements d {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f351487a;

    public i(boolean z16) {
        this.f351487a = z16;
    }

    @Override // s21.d
    public String a() {
        return this.f351487a ? "M-SEARCH * HTTP/1.1\r\nST:ssdp:all\r\nHOST: [FF0x::C]:1900\r\nMX: 3\r\nMAN: \"ssdp:discover\"\r\n\r\n" : "M-SEARCH * HTTP/1.1\r\nST:ssdp:all\r\nHOST: 239.255.255.250:1900\r\nMX: 3\r\nMAN: \"ssdp:discover\"\r\n\r\n";
    }
}
