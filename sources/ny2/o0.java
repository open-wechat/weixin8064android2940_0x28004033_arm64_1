package ny2;

import com.google.protobuf.d4;
import com.google.protobuf.j6;
import com.google.protobuf.r3;
import com.google.protobuf.v5;
import com.google.protobuf.x5;

/* loaded from: classes14.dex */
public abstract class o0 {

    /* renamed from: a */
    public static final r3 f315432a;

    /* renamed from: b */
    public static final j6 f315433b;

    /* renamed from: c */
    public static final r3 f315434c;

    /* renamed from: d */
    public static final j6 f315435d;

    /* renamed from: e */
    public static final r3 f315436e;

    /* renamed from: f */
    public static final j6 f315437f;

    /* renamed from: g */
    public static final r3 f315438g;

    /* renamed from: h */
    public static final j6 f315439h;

    /* renamed from: i */
    public static final r3 f315440i;

    /* renamed from: j */
    public static final j6 f315441j;

    /* renamed from: k */
    public static final r3 f315442k;

    /* renamed from: l */
    public static final j6 f315443l;

    /* renamed from: m */
    public static final r3 f315444m;

    /* renamed from: n */
    public static final j6 f315445n;

    /* renamed from: o */
    public static final r3 f315446o;

    /* renamed from: p */
    public static final j6 f315447p;

    /* renamed from: q */
    public static final r3 f315448q;

    /* renamed from: r */
    public static final j6 f315449r;

    /* renamed from: s */
    public static final r3 f315450s;

    /* renamed from: t */
    public static final j6 f315451t;

    /* renamed from: u */
    public static final r3 f315452u;

    /* renamed from: v */
    public static final j6 f315453v;

    /* renamed from: w */
    public static final r3 f315454w;

    /* renamed from: x */
    public static final j6 f315455x;

    /* renamed from: y */
    public static final r3 f315456y;

    /* renamed from: z */
    public static final j6 f315457z;

    static {
        d4 d4VarN = d4.n(new String[]{"\n\u001fmain/ilink_check_resource.proto\u0012\u0005ilink\"@\n\rLocalResource\u0012\u0015\n\rresource_name\u0018\u0001 \u0001(\t\u0012\u0018\n\u0010resource_version\u0018\u0002 \u0001(\r\"0\n\u0012StringKeyValuePair\u0012\u000b\n\u0003key\u0018\u0001 \u0001(\t\u0012\r\n\u0005value\u0018\u0002 \u0001(\t\"^\n\u0005Value\u0012\u0013\n\u000bint64_value\u0018\u0001 \u0001(\u0003\u0012\u0014\n\fdouble_value\u0018\u0002 \u0001(\u0001\u0012\u0014\n\fstring_value\u0018\u0003 \u0001(\t\u0012\u0014\n\fuint64_value\u0018\u0005 \u0001(\u0004\"A\n\u0015ParameterKeyValuePair\u0012\u000b\n\u0003key\u0018\u0001 \u0001(\t\u0012\u001b\n\u0005value\u0018\u0002 \u0001(\u000b2\f.ilink.Value\"\u00a8\u0001\n\u001aGetResourceDescriptionInfo\u0012\u0012\n\nproject_id\u0018\u0001 \u0001(\t\u0012\u0015\n\rresource_name\u0018\u0002 \u0001(\t\u0012-\n\u000flocal_resources\u0018\u0003 \u0003(\u000b2\u0014.ilink.LocalResource\u00120\n\nparameters\u0018\u0004 \u0003(\u000b2\u001c.ilink.ParameterKeyValuePair\"C\n\u0007ExtInfo\u00128\n\u0015string_key_value_list\u0018\u0001 \u0003(\u000b2\u0019.ilink.StringKeyValuePair\"\u00bb\u0001\n\fResourceInfo\u0012\u0012\n\nproject_id\u0018\u0001 \u0001(\t\u0012\u0015\n\rresource_name\u0018\u0002 \u0001(\t\u0012\u0018\n\u0010resource_version\u0018\u0003 \u0001(\r\u0012\u0015\n\rresource_size\u0018\u0004 \u0001(\r\u0012\u000b\n\u0003md5\u0018\u0005 \u0001(\t\u0012\u000b\n\u0003url\u0018\u0006 \u0001(\t\u0012\u0013\n\u000bcreate_time\u0018\u0007 \u0001(\r\u0012 \n\bext_info\u0018\b \u0001(\u000b2\u000e.ilink.ExtInfo\":\n\u0010ResourceResponse\u0012&\n\tresources\u0018\u0001 \u0003(\u000b2\u0013.ilink.ResourceInfo\"V\n\u001fBatchGetResourceDescriptionInfo\u00123\n\breq_list\u0018\u0001 \u0003(\u000b2!.ilink.GetResourceDescriptionInfo\"\u00b1\u0001\n\u001cBatchResourceDescriptionList\u0012>\n\tresp_list\u0018\u0001 \u0003(\u000b2+.ilink.BatchResourceDescriptionList.OneResp\u001aQ\n\u0007OneResp\u0012\u0012\n\nproject_id\u0018\u0001 \u0001(\t\u0012\u000b\n\u0003ret\u0018\u0002 \u0001(\u0005\u0012%\n\u0004resp\u0018\u0003 \u0001(\u000b2\u0017.ilink.ResourceResponse\".\n\tMsgSysCmd\u0012\u000f\n\u0007content\u0018\u0001 \u0001(\t\u0012\u0010\n\bsub_type\u0018\u0002 \u0001(\t\"E\n\u0012ResourceUpdateInfo\u0012\u0015\n\rresource_name\u0018\u0001 \u0001(\t\u0012\u0018\n\u0010resource_version\u0018\u0002 \u0001(\r\"k\n\u001cProjectResourceUpdateMessage\u0012\u0012\n\nproject_id\u0018\u0001 \u0001(\t\u00127\n\u0014resource_update_list\u0018\u0002 \u0003(\u000b2\u0019.ilink.ResourceUpdateInfoB/\n$com.tencent.mm.plugin.ilink.resourceB\u0005ProtoH\u0003"}, new d4[0]);
        r3 r3Var = (r3) d4VarN.l().get(0);
        f315432a = r3Var;
        f315433b = new j6(r3Var, new String[]{"ResourceName", "ResourceVersion"});
        r3 r3Var2 = (r3) d4VarN.l().get(1);
        f315434c = r3Var2;
        f315435d = new j6(r3Var2, new String[]{"Key", "Value"});
        r3 r3Var3 = (r3) d4VarN.l().get(2);
        f315436e = r3Var3;
        f315437f = new j6(r3Var3, new String[]{"Int64Value", "DoubleValue", "StringValue", "Uint64Value"});
        r3 r3Var4 = (r3) d4VarN.l().get(3);
        f315438g = r3Var4;
        f315439h = new j6(r3Var4, new String[]{"Key", "Value"});
        r3 r3Var5 = (r3) d4VarN.l().get(4);
        f315440i = r3Var5;
        f315441j = new j6(r3Var5, new String[]{"ProjectId", "ResourceName", "LocalResources", "Parameters"});
        r3 r3Var6 = (r3) d4VarN.l().get(5);
        f315442k = r3Var6;
        f315443l = new j6(r3Var6, new String[]{"StringKeyValueList"});
        r3 r3Var7 = (r3) d4VarN.l().get(6);
        f315444m = r3Var7;
        f315445n = new j6(r3Var7, new String[]{"ProjectId", "ResourceName", "ResourceVersion", "ResourceSize", "Md5", "Url", "CreateTime", "ExtInfo"});
        r3 r3Var8 = (r3) d4VarN.l().get(7);
        f315446o = r3Var8;
        f315447p = new j6(r3Var8, new String[]{"Resources"});
        r3 r3Var9 = (r3) d4VarN.l().get(8);
        v5[] v5VarArr = new v5[r3Var9.n().size()];
        x5[] x5VarArr = new x5[r3Var9.p().size()];
        r3 r3Var10 = (r3) d4VarN.l().get(9);
        f315448q = r3Var10;
        f315449r = new j6(r3Var10, new String[]{"RespList"});
        r3 r3Var11 = (r3) r3Var10.o().get(0);
        f315450s = r3Var11;
        f315451t = new j6(r3Var11, new String[]{"ProjectId", "Ret", "Resp"});
        r3 r3Var12 = (r3) d4VarN.l().get(10);
        f315452u = r3Var12;
        f315453v = new j6(r3Var12, new String[]{"Content", "SubType"});
        r3 r3Var13 = (r3) d4VarN.l().get(11);
        f315454w = r3Var13;
        f315455x = new j6(r3Var13, new String[]{"ResourceName", "ResourceVersion"});
        r3 r3Var14 = (r3) d4VarN.l().get(12);
        f315456y = r3Var14;
        f315457z = new j6(r3Var14, new String[]{"ProjectId", "ResourceUpdateList"});
    }
}
