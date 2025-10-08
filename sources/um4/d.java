package um4;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF11' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes9.dex */
public class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f374396d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f374397e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f374398f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f374399g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f374400h;

    /* renamed from: i, reason: collision with root package name */
    public static final d f374401i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ d[] f374402m;

    /* JADX INFO: Fake field, exist only in values array */
    d EF3;

    /* JADX INFO: Fake field, exist only in values array */
    d EF5;

    /* JADX INFO: Fake field, exist only in values array */
    d EF7;

    /* JADX INFO: Fake field, exist only in values array */
    d EF9;

    /* JADX INFO: Fake field, exist only in values array */
    d EF11;

    static {
        d dVar = new d("ViewId_WcPayKeyboard_Action_Btn", 0);
        f374396d = dVar;
        d dVar2 = new d("ViewId_WcPayKeyboard_Anim_Action_Btn", 1);
        f374397e = dVar2;
        d dVar3 = new d("ViewId_Do_Luckymoney_Btn", 2);
        d dVar4 = new d("ViewId_Luckymoney_Envelope_View", 3);
        d dVar5 = new d("ViewId_Remittance_Attach_View", 4);
        d dVar6 = new d("ViewId_Luckymoney_Attach_View", 5);
        final String str = "ViewId_Wechat_Pay_View";
        final int i16 = 6;
        d dVar7 = new d(str, i16) { // from class: um4.c
            @Override // java.lang.Enum
            public String toString() {
                return "settings_mm_wallet";
            }
        };
        d dVar8 = new d("ViewId_Balance_Save_Btn", 7);
        f374398f = dVar8;
        d dVar9 = new d("ViewId_Balance_Fetch_Btn", 8);
        f374399g = dVar9;
        d dVar10 = new d("ViewId_Lqt_Save_Btn", 9);
        f374400h = dVar10;
        d dVar11 = new d("ViewId_Lqt_Fetch_Btn", 10);
        f374401i = dVar11;
        f374402m = new d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10, dVar11, new d("ViewId_Bankcard_Option_Menu_View", 11), new d("ViewId_OfflinePay_Plus_Item_view", 12)};
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f374402m.clone();
    }

    public d(String str, int i16, b bVar) {
    }
}
