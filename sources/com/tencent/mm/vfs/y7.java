package com.tencent.mm.vfs;

/* loaded from: classes10.dex */
public abstract class y7 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractFileSystem[] f199943a;

    /* renamed from: b, reason: collision with root package name */
    public static final FileSystem[] f199944b;

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f199945c;

    /* renamed from: d, reason: collision with root package name */
    public static final String[][] f199946d;

    /* renamed from: e, reason: collision with root package name */
    public static final di5.l[] f199947e;

    static {
        NativeFileSystem nativeFileSystem = new NativeFileSystem("${data}/MicroMsg/${dir}");
        NativeFileSystem nativeFileSystem2 = new NativeFileSystem("${sdTo}/MicroMsg/${dir}");
        StatisticsFileSystem statisticsFileSystem = new StatisticsFileSystem(new NativeFileSystem("${sdFrom}/MicroMsg/${dir}"), false);
        l4 l4Var = l4.f199752a;
        statisticsFileSystem.a("${dir}", l4Var);
        StatisticsFileSystem statisticsFileSystem2 = new StatisticsFileSystem(new MigrationFileSystem("${sdFrom}", "${sdFrom}", nativeFileSystem2, statisticsFileSystem), false);
        n6 n6Var = n6.f199781a;
        statisticsFileSystem2.a("${dir}", n6Var);
        a0[] a0VarArr = {statisticsFileSystem2};
        NativeFileSystem nativeFileSystem3 = new NativeFileSystem("${data}/MicroMsg/${account}/${dir}");
        NativeFileSystem nativeFileSystem4 = new NativeFileSystem("${sdTo}/MicroMsg/${accountSalt}/${dir}");
        StatisticsFileSystem statisticsFileSystem3 = new StatisticsFileSystem(new NativeFileSystem("${sdFrom}/MicroMsg/${accountSd}/${dir}"), false, null, ph5.b0.c(".ref"));
        statisticsFileSystem3.a("${dir}", l4Var);
        StatisticsFileSystem statisticsFileSystem4 = new StatisticsFileSystem(new MigrationFileSystem("${sdFrom}", "${sdFrom}", nativeFileSystem4, new h1(new NativeFileSystem("${sdTo}/MicroMsg/${accountSd}/${dir}"), "${accountSd}", "accountSd"), new h1(statisticsFileSystem3, "${accountSd}", "accountSd")), false);
        statisticsFileSystem4.a("${dir}", n6Var);
        a0[] a0VarArr2 = {statisticsFileSystem4};
        NativeFileSystem nativeFileSystem5 = new NativeFileSystem("${dataCache}/${dir}");
        a0[] a0VarArr3 = {new NativeFileSystem("${data}/MicroMsg/${dir}")};
        NativeFileSystem nativeFileSystem6 = new NativeFileSystem("${dataCache}/${account}/${dir}");
        a0[] a0VarArr4 = {new NativeFileSystem("${data}/MicroMsg/${account}/${dir}")};
        NativeFileSystem nativeFileSystem7 = new NativeFileSystem("${sdTo}/MicroMsg/${dir}");
        StatisticsFileSystem statisticsFileSystem5 = new StatisticsFileSystem(new NativeFileSystem("${sdFrom}/MicroMsg/${dir}"), false, null, ph5.b0.c(".ref"));
        statisticsFileSystem5.a("${dir}", l4Var);
        f199943a = new AbstractFileSystem[]{new NativeFileSystem("${data}/MicroMsg/${dir}"), new NativeFileSystem("${data}/MicroMsg/${account}/${dir}"), new NativeFileSystem("${dataCache}/${dir}"), new NativeFileSystem("${dataCache}/${account}/${dir}"), new MigrationFileSystem(false, false, (FileSystem) nativeFileSystem, a0VarArr), new MigrationFileSystem(false, false, (FileSystem) nativeFileSystem3, a0VarArr2), new MigrationFileSystem(true, true, (FileSystem) nativeFileSystem5, a0VarArr3), new MigrationFileSystem(true, true, (FileSystem) nativeFileSystem6, a0VarArr4), new NativeFileSystem("${sdTo}/MicroMsg/${dir}"), new NativeFileSystem("${sdTo}/MicroMsg/${accountSalt}/${dir}"), new NativeFileSystem("${sdToCache}/${dir}"), new NativeFileSystem("${sdToCache}/${accountSalt}/${dir}"), new MigrationFileSystem("${sdFrom}", "${sdFrom}", nativeFileSystem7, statisticsFileSystem5), new MigrationFileSystem("${sdFrom}", "${sdFrom}", "${sdFrom}${noStrip}", null, null, new NativeFileSystem("${sdTo}/MicroMsg/${accountSalt}/${dir}"), new h1(new NativeFileSystem("${sdTo}/MicroMsg/${accountSd}/${dir}"), "${accountSd}", "accountSd"), new h1(new StatisticsFileSystem(new NativeFileSystem("${sdFrom}/MicroMsg/${accountSd}/${dir}"), false, null, ph5.b0.c(".ref")), "${accountSd}", "accountSd")), new NativeFileSystem("${sdToCache}/${dir}"), new NativeFileSystem("${sdToCache}/${accountSalt}/${dir}")};
        f199944b = new FileSystem[]{null, null, new DeleteAllFileSystem(new NativeFileSystem("${data}/MicroMsg/${dir}")), new DeleteAllFileSystem(new NativeFileSystem("${data}/MicroMsg/${account}/${dir}")), null, null, new MaintenanceGroup(new DeleteAllFileSystem(new NativeFileSystem("${sdToCache}/${dir}")), new DeleteAllFileSystem(new NativeFileSystem("${sdTo}/MicroMsg/${dir}")), new DeleteAllFileSystem(new NativeFileSystem("${sdFrom}/MicroMsg/${dir}"))), new MaintenanceGroup(new h1(new DeleteAllFileSystem(new NativeFileSystem("${sdToCache}/${accountSd}/${dir}")), "${accountSd}", "accountSd"), new h1(new DeleteAllFileSystem(new NativeFileSystem("${sdTo}/MicroMsg/${accountSd}/${dir}")), "${accountSd}", "accountSd"), new h1(new DeleteAllFileSystem(new NativeFileSystem("${sdFrom}/MicroMsg/${accountSd}/${dir}")), "${accountSd}", "accountSd")), new DeleteAllFileSystem(new NativeFileSystem("${sdFrom}/MicroMsg/${dir}")), new MaintenanceGroup(new h1(new DeleteAllFileSystem(new NativeFileSystem("${sdFrom}/MicroMsg/${accountSd}/${dir}")), "${accountSd}", "accountSd")), new MaintenanceGroup(new DeleteAllFileSystem(new NativeFileSystem("${sdTo}/MicroMsg/${dir}")), new DeleteAllFileSystem(new NativeFileSystem("${sdFrom}/MicroMsg/${dir}"))), new MaintenanceGroup(new DeleteAllFileSystem(new NativeFileSystem("${sdToCache}/${account}/${dir}")), new h1(new DeleteAllFileSystem(new NativeFileSystem("${sdTo}/MicroMsg/${accountSd}/${dir}")), "${accountSd}", "accountSd"), new h1(new DeleteAllFileSystem(new NativeFileSystem("${sdFrom}/MicroMsg/${accountSd}/${dir}")), "${accountSd}", "accountSd")), null, null, new MaintenanceGroup(new DeleteAllFileSystem(new NativeFileSystem("${sdTo}/MicroMsg/${dir}")), new DeleteAllFileSystem(new NativeFileSystem("${sdFrom}/MicroMsg/${dir}"))), new MaintenanceGroup(new DeleteAllFileSystem(new NativeFileSystem("${sdToCache}/${account}/${dir}")), new h1(new DeleteAllFileSystem(new NativeFileSystem("${sdTo}/MicroMsg/${accountSd}/${dir}")), "${accountSd}", "accountSd"), new h1(new DeleteAllFileSystem(new NativeFileSystem("${sdFrom}/MicroMsg/${accountSd}/${dir}")), "${accountSd}", "accountSd"))};
        f199945c = new String[]{"${data}/MicroMsg/", "${data}/MicroMsg/${account}/", "${dataCache}/", "${dataCache}/${account}/", "${data}/MicroMsg/", "${data}/MicroMsg/${account}/", "${dataCache}/", "${dataCache}/${account}/", "${sdTo}/MicroMsg/", "${sdTo}/MicroMsg/${accountSd}/", "${sdToCache}/", "${sdToCache}/${accountSd}/", "${sdTo}/MicroMsg/", "${sdTo}/MicroMsg/${accountSd}/", "${sdToCache}/", "${sdToCache}/${accountSd}/"};
        f199946d = new String[][]{new String[]{"${data}/MicroMsg/"}, new String[]{"${data}/MicroMsg/${account}/"}, new String[]{"${dataCache}/", "${data}/MicroMsg/"}, new String[]{"${dataCache}/${account}/", "${data}/MicroMsg/${account}/"}, new String[]{"${data}/MicroMsg/", "${sdTo}/MicroMsg/", "${sdFrom}/MicroMsg/"}, new String[]{"${data}/MicroMsg/${account}/", "${sdTo}/MicroMsg/${accountSd}/", "${sdFrom}/MicroMsg/${accountSd}/"}, new String[]{"${dataCache}/", "${data}/MicroMsg/", "${sdToCache}/", "${sdTo}/MicroMsg/${accountSd}/"}, new String[]{"${dataCache}/${account}/", "${data}/MicroMsg/${account}/", "${sdToCache}/${accountSd}/", "${sdTo}/MicroMsg/${accountSd}/"}, new String[]{"${sdTo}/MicroMsg/"}, new String[]{"${sdTo}/MicroMsg/${accountSd}/"}, new String[]{"${sdToCache}/", "${sdTo}/MicroMsg/"}, new String[]{"${sdToCache}/${accountSd}/", "${sdTo}/MicroMsg/${accountSd}/"}, new String[]{"${sdTo}/MicroMsg/", "${sdFrom}/MicroMsg/"}, new String[]{"${sdTo}/MicroMsg/${accountSd}/", "${sdFrom}/MicroMsg/${accountSd}/"}, new String[]{"${sdToCache}/", "${sdTo}/MicroMsg/"}, new String[]{"${sdToCache}/${accountSd}/", "${sdTo}/MicroMsg/${accountSd}/"}};
        f199947e = new di5.l[]{u7.f199897d, v7.f199904d, w7.f199915d, x7.f199929d};
    }
}
