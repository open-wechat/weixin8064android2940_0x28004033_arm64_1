package ei3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class v {

    /* renamed from: d, reason: collision with root package name */
    public static final v f221696d;

    /* renamed from: e, reason: collision with root package name */
    public static final v f221697e;

    /* renamed from: f, reason: collision with root package name */
    public static final v f221698f;

    /* renamed from: g, reason: collision with root package name */
    public static final v f221699g;

    /* renamed from: h, reason: collision with root package name */
    public static final v f221700h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ v[] f221701i;

    static {
        v vVar = new v("StoryComm", 0);
        f221696d = vVar;
        v vVar2 = new v("SNSComm", 1);
        f221697e = vVar2;
        v vVar3 = new v("WXGGame", 2);
        f221698f = vVar3;
        v vVar4 = new v("ListenAPP", 3);
        v vVar5 = new v("WeiShi", 4);
        v vVar6 = new v("StoryPic", 5);
        v vVar7 = new v("Chatting", 6);
        f221699g = vVar7;
        v vVar8 = new v("ChatVideo", 7);
        v vVar9 = new v("Collection", 8);
        v vVar10 = new v("CameraApp", 9);
        v vVar11 = new v("Finder", 10);
        f221700h = vVar11;
        v[] vVarArr = {vVar, vVar2, vVar3, vVar4, vVar5, vVar6, vVar7, vVar8, vVar9, vVar10, vVar11};
        f221701i = vVarArr;
        wh5.b.a(vVarArr);
    }

    public v(String str, int i16) {
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f221701i.clone();
    }
}
