package cj0;

import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnConstraint;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;
import com.tencent.wcdb.winq.StatementCreateIndex;

/* loaded from: classes10.dex */
public class b implements TableBinding {

    /* renamed from: a, reason: collision with root package name */
    public static final Binding f23959a;

    /* renamed from: b, reason: collision with root package name */
    public static final b f23960b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f23961c;

    /* renamed from: d, reason: collision with root package name */
    public static final Field f23962d;

    /* renamed from: e, reason: collision with root package name */
    public static final Field f23963e;

    /* renamed from: f, reason: collision with root package name */
    public static final Field f23964f;

    /* renamed from: g, reason: collision with root package name */
    public static final Field f23965g;

    /* renamed from: h, reason: collision with root package name */
    public static final Field f23966h;

    /* renamed from: i, reason: collision with root package name */
    public static final Field f23967i;

    static {
        Binding binding = new Binding();
        f23959a = binding;
        b bVar = new b();
        f23960b = bVar;
        Field field = new Field("sessionId", bVar, 1, false, true);
        f23961c = field;
        ColumnType columnType = ColumnType.Text;
        ColumnDef columnDef = new ColumnDef(field, columnType);
        columnDef.constraint(new ColumnConstraint().primaryKey());
        binding.addColumnDef(columnDef);
        Field field2 = new Field("toUserName", bVar, 2, false, false);
        f23962d = field2;
        binding.addColumnDef(new ColumnDef(field2, columnType));
        binding.addIndex("FinderLiveShopSession_toUserName_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field2));
        Field field3 = new Field("selfUserName", bVar, 3, false, false);
        f23963e = field3;
        binding.addColumnDef(new ColumnDef(field3, columnType));
        binding.addIndex("FinderLiveShopSession_selfUserName_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field3));
        Field field4 = new Field("liveId", bVar, 4, false, false);
        f23964f = field4;
        ColumnType columnType2 = ColumnType.Integer;
        binding.addColumnDef(new ColumnDef(field4, columnType2));
        binding.addIndex("FinderLiveShopSession_liveId_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field4));
        Field field5 = new Field("roleType", bVar, 5, false, false);
        f23965g = field5;
        binding.addColumnDef(new ColumnDef(field5, columnType2));
        binding.addIndex("FinderLiveShopSession_roleType_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field5));
        Field field6 = new Field("insertTime", bVar, 6, false, false);
        f23966h = field6;
        binding.addColumnDef(new ColumnDef(field6, columnType2));
        Field field7 = new Field("selfEncryptedUserName", bVar, 7, false, false);
        f23967i = field7;
        binding.addColumnDef(new ColumnDef(field7, columnType));
        binding.addIndex("FinderLiveShopSession_selfEncryptedUserName_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field7));
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f23961c, f23962d, f23963e, f23964f, f23965g, f23966h, f23967i};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f23959a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        d dVar = (d) obj;
        switch (field.getFieldId()) {
            case 1:
                String str = dVar.f23979a;
                if (str == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str, i16);
                    break;
                }
            case 2:
                String str2 = dVar.f23980b;
                if (str2 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str2, i16);
                    break;
                }
            case 3:
                String str3 = dVar.f23981c;
                if (str3 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str3, i16);
                    break;
                }
            case 4:
                Long l16 = dVar.f23982d;
                if (l16 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindInteger(l16, i16);
                    break;
                }
            case 5:
                preparedStatement.bindInteger(dVar.f23983e, i16);
                break;
            case 6:
                preparedStatement.bindInteger(dVar.f23984f, i16);
                break;
            case 7:
                String str4 = dVar.f23985g;
                if (str4 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str4, i16);
                    break;
                }
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return d.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        d dVar = (d) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            switch (field.getFieldId()) {
                case 1:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        dVar.f23979a = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        dVar.f23980b = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        dVar.f23981c = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        dVar.f23982d = Long.valueOf(preparedStatement.getLong(i16));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    dVar.f23983e = preparedStatement.getInt(i16);
                    break;
                case 6:
                    dVar.f23984f = preparedStatement.getInt(i16);
                    break;
                case 7:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        dVar.f23985g = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
            }
            i16++;
        }
        return dVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
