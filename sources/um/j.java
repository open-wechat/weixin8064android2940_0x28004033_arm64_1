package um;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f374190d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m mVar) {
        super(0);
        this.f374190d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f374190d.getIntent().getStringExtra("RoomInfo_Id");
    }
}
